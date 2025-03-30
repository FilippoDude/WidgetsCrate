import 'package:flutter/material.dart';
import 'package:flutter_svg/svg.dart';


class HomePage extends StatelessWidget{
  const HomePage({super.key});
  
  get onPressed => null;

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('Widgets',
          style: TextStyle(
            color: Colors.white70,
            fontSize: 18,
            fontWeight: FontWeight.bold
          )
        ),
        backgroundColor: Colors.black,
        centerTitle: true,
        leading: Center(
            child: Container(
              width: 36,
              height: 36,
              alignment: Alignment.center - Alignment(0.2, 0),
              decoration: BoxDecoration(
                color: Colors.grey,
                borderRadius: BorderRadius.circular(5)
              ),
              child: SvgPicture.asset(
                "assets/icons/Arrow_drop_left.svg",
              ),
            ),
        ),
      ),
      body: Container(
        width: double.infinity,
        decoration: BoxDecoration(
          color: Colors.black87
        ),
        
        child: Column(
          children: [
            
            Padding(
              padding: EdgeInsets.only(top: 10),
              child: FractionallySizedBox(
                widthFactor: 0.8,
                child: Column(
                  spacing: 10,
                  children: [
                    homeWidgetsRow(text: "Small Widget"),
                    homeWidgetsRow(text: "Medium Widget"),
                    homeWidgetsRow(text: "Big Widget")
                  ]
                ),
              ),
            ),
          ],
        ),
      ),
    );
  }

  Container homeWidgetsRow({required String text}){
    return Container(
      height: 160,
      decoration: BoxDecoration(
        color: Colors.black26.withValues().withValues(alpha: 0.5),
        borderRadius: BorderRadius.circular(16)
      ),
      child: ClipRRect(
        borderRadius: BorderRadius.circular(16),
        child: Column(
          children: [
            Flexible( // Only used inside Column Or Row
              flex: 8,
              child: Container(
                decoration: BoxDecoration(),
                alignment: Alignment.topLeft,
                child: Padding(
                  padding: const EdgeInsets.all(8),
                  child: Text(text, 
                    style: TextStyle(
                      color: Colors.white70,
                      fontFamily: "Poppins",
                      fontWeight: FontWeight.normal
                    ),
                  ),
                ),
              ),
            ), 
            Flexible(
              flex: 2,
              child: Container(
                decoration: BoxDecoration(
                  color: Colors.green
                ),
                child: Row(
                  children: [
                    Flexible(
                      flex: 8,
                      child: Container(

                      )
                    ),
                    Flexible(
                      flex: 1,
                      child: Container(
                        decoration: BoxDecoration(

                        ),
                        alignment: Alignment.center,
                        child: SvgPicture.asset("assets/icons/Add_square.svg"),
                      )
                    )
                  ],
                ),
              ),
            )
          ],
        ),
      ),
    );
  }
}