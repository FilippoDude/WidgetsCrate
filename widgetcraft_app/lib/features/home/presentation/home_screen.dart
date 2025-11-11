import 'dart:ffi';
import 'dart:ui';

import 'package:flutter/material.dart';
import 'package:flutter_svg/svg.dart';
import 'package:hive_flutter/hive_flutter.dart';
import 'package:widgetcraft_app/core/widget_configs.dart';
import 'package:widgetcraft_app/features/home/models/home_args.dart';
import 'package:widgetcraft_app/features/home/presentation/pages/active_widgets_screen.dart';
import 'package:widgetcraft_app/features/tutorial/models/tutorial_args.dart';
import 'package:widgetcraft_app/features/widget_options/models/widgets_options_args.dart';
import 'package:widgetcraft_app/features/home/presentation/widgets/navbar.dart';

class HomePage extends StatelessWidget {
  final Animation<double>? animation;
  final HomeArguments arguments;
  const HomePage({
    super.key,
    this.animation,
    this.arguments = const HomeArguments(HomeSectionsType.home),
  });

  get onPressed => null;

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: appBar(context: context, currentPage: arguments),
      body: Stack(
        alignment: Alignment.center,
        children: [
          if (arguments.section == HomeSectionsType.home)
            Positioned.fill(
              child: Container(
                width: double.infinity,
                decoration: BoxDecoration(color: Color(0xFF8D86C9)),
                child: SlideTransition(
                  position: Tween<Offset>(
                    begin: Offset(-1, 0),
                    end: Offset(0, 0),
                  ).animate(
                    animation != null
                        ? CurvedAnimation(
                          parent: animation!,
                          curve: Curves.ease,
                        )
                        : const AlwaysStoppedAnimation(1.0),
                  ),
                  child: SingleChildScrollView(
                    scrollDirection: Axis.vertical,
                    child: Column(
                      children: [
                        Padding(
                          padding: EdgeInsets.only(top: 10),
                          child: FractionallySizedBox(
                            widthFactor: 0.8,
                            child: Column(
                              spacing: 10,
                              children: [
                                ...availableWidgets.map((widgetInfo) {
                                  return GestureDetector(
                                    onTap: () {
                                      Navigator.pushNamed(
                                        context,
                                        '/widgetoptions',
                                        arguments: WidgetOptionsArguments(
                                          WidgetSectionsType.settings,
                                          widgetInfo,
                                          null,
                                        ),
                                      );
                                    },
                                    child: _homeWidgetsRow(
                                      widgetInfo: widgetInfo,
                                    ),
                                  );
                                }),
                                Padding(
                                  padding: EdgeInsets.only(top: 10),
                                  child: Container(
                                    width: double.infinity,
                                    alignment: Alignment.center,
                                    padding: EdgeInsets.only(
                                      right: 20,
                                      left: 20,
                                    ),
                                    height: 60,
                                    decoration: BoxDecoration(
                                      borderRadius: BorderRadius.circular(8),
                                      color: Color.fromARGB(99, 36, 32, 56),
                                    ),
                                    child: Text(
                                      'Leave your ideas of more widgets on my Discord!',
                                      textAlign: TextAlign.center,
                                      style: TextStyle(
                                        color: Color(0xFFF7ECE1),
                                        fontFamily: "Poppins",
                                        fontWeight: FontWeight.bold,
                                      ),
                                    ),
                                  ),
                                ),

                                const SizedBox(height: 300),
                              ],
                            ),
                          ),
                        ),
                      ],
                    ),
                  ),
                ),
              ),
            )
          else if (arguments.section == HomeSectionsType.activeWidgets)
            ActiveWidgetsPage(),
          Navbar(animation: animation, currentPage: arguments),
        ],
      ),
    );
  }

  AppBar appBar({
    required BuildContext context,
    required HomeArguments currentPage,
  }) {
    String text = "";
    if (currentPage.section == HomeSectionsType.home) {
      text = 'Widgets Selection';
    } else if (currentPage.section == HomeSectionsType.activeWidgets) {
      text = 'Edit Active Widgets';
    }
    return AppBar(
      title: Text(
        text,
        style: TextStyle(
          color: Color(0xFFF7ECE1),
          fontSize: 18,
          fontWeight: FontWeight.bold,
        ),
      ),
      backgroundColor: Color(0xFF242038),
      centerTitle: true,
      automaticallyImplyLeading: false,
      actions: [
        GestureDetector(
          onTap: () {
            Navigator.pushNamed(
              context,
              '/tutorialpage',
              arguments: TutorialPageArgs(section: TutorialPageType.help),
            );
          },
          child: Padding(
            padding: const EdgeInsets.only(right: 10.0),
            child: Container(
              width: 36,
              height: 36,
              alignment: Alignment.center - Alignment(0.2, 0),
              decoration: BoxDecoration(
                color: Colors.transparent,
                borderRadius: BorderRadius.circular(5),
              ),
              child: SvgPicture.asset("assets/icons/Question.svg"),
            ),
          ),
        ),
      ],
      /*leading: Center(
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
      ),*/
    );
  }

  Container _homeWidgetsRow({required WidgetInfo widgetInfo}) {
    return Container(
      height: 160,
      decoration: BoxDecoration(
        color: Colors.black26.withValues(alpha: 0.5),
        borderRadius: BorderRadius.circular(16),
        boxShadow: [
          BoxShadow(
            color: Color(0xFF242038),
            blurRadius: 4.0,
            spreadRadius: 2.0,
            offset: Offset(2, 4),
          ),
        ],
      ),
      child: ClipRRect(
        borderRadius: BorderRadius.circular(16),
        child: Container(
          decoration: BoxDecoration(
            image: DecorationImage(
              image: AssetImage(widgetInfo.widgetInstance.previewImagePath),
              fit: BoxFit.cover,
              opacity: 1,
            ),
          ),
          // BACKGROUND FILTER == CRASH?!?!
          child: //BackdropFilter(
          //filter: ImageFilter.blur(sigmaX: 3, sigmaY: 3),
          //child:
          Column(
            children: [
              Flexible(
                // Only used inside Column Or Row
                flex: 8,
                child: Container(
                  decoration: BoxDecoration(),
                  alignment: Alignment.topLeft,
                ),
              ),
              Flexible(
                flex: 2,
                child: Container(
                  decoration: BoxDecoration(),
                  child: Row(
                    children: [
                      ClipRRect(
                        borderRadius: BorderRadius.only(
                          topRight: Radius.circular(10),
                        ),
                        child: Container(
                          height: double.infinity,
                          decoration: BoxDecoration(color: Color(0xFF242038)),
                          alignment: Alignment.center,
                          child: Padding(
                            padding: const EdgeInsets.only(
                              left: 8.0,
                              right: 8.0,
                            ),
                            child: Text(
                              widgetInfo.widgetInstance.title,
                              textAlign: TextAlign.center,
                              style: TextStyle(
                                color: Color(0xFFF7ECE1),
                                fontFamily: "Poppins",
                                fontWeight: FontWeight.bold,
                              ),
                            ),
                          ),
                        ),
                      ),

                      Spacer(),

                      /*ClipRRect(
                          borderRadius: BorderRadius.only(topLeft: Radius.circular(5)),
                          child: Container(
                            height: double.infinity,
                            decoration: BoxDecoration(
                              color: Color(0x4f725AC1),
                              backgroundBlendMode: BlendMode.difference
                            ),
                            child: Padding(
                              padding: const EdgeInsets.only(right: 8.0, left: 8.0),
                              child: Container(
                                decoration: BoxDecoration(
                                        
                                ),
                                alignment: Alignment.center,
                                child: SvgPicture.asset("assets/icons/Add_square.svg"),
                              ),
                            ),
                          ),
                        )*/
                    ],
                  ),
                ),
              ),
            ],
          ),
          //),
        ),
      ),
    );
  }
}
