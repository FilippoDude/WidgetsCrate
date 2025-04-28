
import 'package:flutter/material.dart';
import 'package:flutter_svg/svg.dart';
import 'package:widgetcraft_app/features/home/models/home_args.dart';
import 'package:widgetcraft_app/features/tutorial/models/tutorial_args.dart';

class TutorialPage3 extends StatelessWidget {
  final Animation<double> animation;
  const TutorialPage3({super.key, required this.animation});

  @override
  Widget build(BuildContext context) {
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
                  begin: Offset(1, 0), end: Offset(0, 0),
                ).animate( 
                  CurvedAnimation(parent: animation, curve: const Interval(0, 0.2, curve: Curves.easeIn))
                ),
                child: Column(
                  crossAxisAlignment: CrossAxisAlignment.center,
                  mainAxisAlignment: MainAxisAlignment.center,
                  children: [
                    SvgPicture.asset("assets/icons/Eye.svg", width: 100, height: 100,),
                    Text("Free/Original assets", 
                      textAlign: TextAlign.center,
                      style: TextStyle(
                        fontSize: 24,
                        color: Colors.white,
                        fontFamily: "Poppins",
                        fontWeight: FontWeight.bold
                      ),
                    ),
                    Padding(
                      padding: const EdgeInsets.only(right: 10, left: 10, top: 5),
                      child: Text("Most of the assets that have been used are original or are free to use.", 
                        textAlign: TextAlign.center,
                        style: TextStyle(
                          fontSize: 16,
                          color: Colors.white70,
                          fontFamily: "Poppins",
                          fontWeight: FontWeight.bold
                        ),
                      ),
                    ),
                    Padding(
                      padding: const EdgeInsets.only(right: 80, left: 80, top: 5),
                      child: Text("Any use of copyrighted material is not intentional, if present contact us.", 
                        textAlign: TextAlign.center,
                        style: TextStyle(
                          fontSize: 8,
                          color: Colors.white54,
                          fontFamily: "Poppins",
                          fontWeight: FontWeight.bold
                        ),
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
                            ),                            
                            ClipRRect(
                              borderRadius: BorderRadius.circular(10),
                              child: Container(
                                width: 40,
                                height: 6,
                                color: Colors.white,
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
                      Navigator.pushReplacementNamed(context, "/homepage");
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
  }
}