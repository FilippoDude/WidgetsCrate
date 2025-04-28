import 'package:flutter/material.dart';
import 'package:flutter_svg/svg.dart';

AppBar defaultAppbar({required BuildContext context, required String title, required int? id, required Future<void> Function() addWidgetFunction}) {
  var actionsText = id != null ? id.toString() : null;
  return AppBar(
    title: Text(title,
      style: TextStyle(
        color: Colors.white,
        fontSize: 18,
        fontWeight: FontWeight.bold
      )
    ),
    backgroundColor: Colors.black,
    centerTitle: true,
    leading: Center(
        child: GestureDetector(
          onTap: () => {
            if (Navigator.canPop(context)) {
              Navigator.pop(context)
            }
          },
          child: Container(
            width: 36,
            height: 36,
            alignment: Alignment.center - Alignment(0.2, 0),
            decoration: BoxDecoration(
              color: Colors.transparent,
              borderRadius: BorderRadius.circular(5)
            ),
            child: SvgPicture.asset(
              "assets/icons/Arrow_drop_left.svg",
            ),
          ),
        ),
    ),
    actions: [
      Padding(
        padding: const EdgeInsets.only(right: 10.0),
        child: actionsText != null ? 
        Text(actionsText,
          
          style: TextStyle(
            color: Colors.white,
            fontSize: 18,
            fontWeight: FontWeight.bold
          )
        )
        :
        GestureDetector(
          onTap: () => {addWidgetFunction()},
          child: Container(
            width: 36,
            height: 36,
            alignment: Alignment.center - Alignment(0.2, 0),
            decoration: BoxDecoration(
              color: Colors.transparent,
              borderRadius: BorderRadius.circular(5)
            ),
            child: SvgPicture.asset(
              "assets/icons/Widget_add.svg",
            ),
          ),
        ),
      ),
    ],

  );
}