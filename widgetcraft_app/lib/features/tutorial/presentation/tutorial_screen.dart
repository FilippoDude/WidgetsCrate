
import 'package:flutter/material.dart';
import 'package:hive_flutter/hive_flutter.dart';
import 'package:widgetcraft_app/features/home/models/home_args.dart';
import 'package:widgetcraft_app/features/tutorial/models/tutorial_args.dart';
import 'package:widgetcraft_app/features/tutorial/presentation/pages/tutorial_help_page.dart';
import 'package:widgetcraft_app/features/tutorial/presentation/pages/tutorial_page_2.dart';
import 'package:widgetcraft_app/features/tutorial/presentation/pages/tutorial_page_3.dart';

class TutorialPage extends StatelessWidget {
  final Animation<double> animation;
  final TutorialPageArgs? arguments;
  const TutorialPage({super.key, required this.animation, required this.arguments});

  @override
  Widget build(BuildContext context) {
    
    if(arguments == null || arguments!.section == TutorialPageType.tutorial1) {
      return Scaffold(
        body: Container(
          decoration: BoxDecoration(
            color: Color(0xFF242038)
          ),
          child: Flex(
            direction: Axis.vertical,
            spacing: 20,
            children: [
              Expanded(flex: 1, child: SizedBox(),),
              SlideTransition(
                position: Tween<Offset>(
                  begin: Offset(0, -1), end: Offset(0, 0),
                ).animate( 
                  CurvedAnimation(parent: animation, curve: const Interval(0, 0.2, curve: Curves.easeIn))
                ),
                child: Column(
                  children: [
                    Text("Welcome to Widgets Crate", 
                      textAlign: TextAlign.center,
                      style: TextStyle(
                        fontSize: 40,
                        color: Colors.white,
                        fontFamily: "Poppins",
                        fontWeight: FontWeight.bold
                      ),
                    ),
                    Padding(
                      padding: EdgeInsets.only(top: 20),
                      child: SizedBox(
                        width: 140,
                        child: Row(
                          spacing: 10,
                          children: [
                            ClipRRect(
                              borderRadius: BorderRadius.circular(10),
                              child: Container(
                                width: 40,
                                height: 6,
                                color: Colors.white,
                              )
                            ),                  
                            ClipRRect(
                              borderRadius: BorderRadius.circular(10),
                              child: Container(
                                width: 40,
                                height: 6,
                                color: Colors.white70,
                              )
                            ),                            
                            ClipRRect(
                              borderRadius: BorderRadius.circular(10),
                              child: Container(
                                width: 40,
                                height: 6,
                                color: Colors.white70,
                              )
                            )
                          ],
                        ),
                      ),
                    )
                  ]
                )
              ),
              Expanded(
                flex: 2, 
                child: Container(
                  alignment: Alignment.topCenter,
                  child: TextButton(
                    onPressed: (){
                      Navigator.pushReplacementNamed(context, "/tutorialpage", arguments: TutorialPageArgs(section: TutorialPageType.tutorial2));
                    }, 
                    child: ClipRRect(
                      borderRadius: BorderRadius.circular(5),
                      child: Container(
                        width: 200,
                        height: 50,
                        decoration: BoxDecoration(color: Color(0xFF8D86C9)),
                        alignment: Alignment.center,
                        child: Text("Continue", 
                          textAlign: TextAlign.center,
                          style: TextStyle(
                            color: Colors.white,
                            fontFamily: "Poppins",
                            fontWeight: FontWeight.normal
                          ),
                        ),
                      ),
                    )
                  ),
                )
              ),
            ],
          ),
        ),
      );
    } else if (arguments!.section == TutorialPageType.tutorial2){
      return TutorialPage2(animation: animation);
    } else if (arguments!.section == TutorialPageType.tutorial3){
      return TutorialPage3(animation: animation);
    } else if (arguments!.section == TutorialPageType.help){
      return TutorialHelpPage(animation: animation);
    }
    return Scaffold();
  }

  Container _section(){
    return Container();
  }
}