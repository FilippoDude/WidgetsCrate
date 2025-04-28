
import 'package:flutter/material.dart';
import 'package:widgetcraft_app/features/home/models/home_args.dart';

class TutorialHelpPage extends StatelessWidget {
  final Animation<double> animation;
  const TutorialHelpPage({super.key, required this.animation});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
        body: Container(
          decoration: BoxDecoration(
            color: Color(0xFF242038)
          ),
          child: Flex(
            direction: Axis.vertical,
            spacing: 25,
            children: [
              Expanded(flex: 1, child: SizedBox(),),
              SlideTransition(
                position: Tween<Offset>(
                  begin: Offset(1, 0), end: Offset(0, 0),
                ).animate( 
                  CurvedAnimation(parent: animation, curve: const Interval(0, 0.2, curve: Curves.easeIn))
                ),
                child: Padding(
                  padding: EdgeInsets.only(right: 10, left: 10),
                  child: ClipRRect(
                    borderRadius: BorderRadius.circular(10),
                    child: Container(
                      width: double.infinity,
                      height: 175,
                      decoration: BoxDecoration(
                        color: Colors.white
                      ),
                      child: Column(
                        children: [
                          Expanded(
                            flex: 10,
                            child: Container(
                              decoration: BoxDecoration(
                                color: Colors.black,
                              ),
                              width: double.infinity,
                              child: Image.asset("assets/images/tutorial_gif_1.gif")
                            )
                          ),
                          Expanded(
                            flex: 4,
                            child: Container(
                              alignment: Alignment.centerLeft,
                              decoration: BoxDecoration(color: Color.fromARGB(255, 90, 90, 90)
                              ),
                              child: Padding(
                                padding: const EdgeInsets.only(left: 8.0),
                                child: Column(
                                  mainAxisAlignment: MainAxisAlignment.center,
                                  crossAxisAlignment: CrossAxisAlignment.start,
                                  children: [
                                    Text("Add widgets", 
                                        textAlign: TextAlign.center,
                                        style: TextStyle(
                                          color: Colors.white,
                                          fontFamily: "Poppins",
                                          fontWeight: FontWeight.bold
                                        ),
                                      ),
                                      Text("It's simple, really!", 
                                        textAlign: TextAlign.center,
                                        style: TextStyle(
                                          color: Colors.white,
                                          fontFamily: "Poppins",
                                          fontWeight: FontWeight.normal
                                        ),
                                      ),
                                  ],
                                ),
                              ),
                            )
                          )
                        ],
                      ),
                            
                    ),
                  ),
                ),
              ),
              SlideTransition(
                position: Tween<Offset>(
                  begin: Offset(-1, 0), end: Offset(0, 0),
                ).animate( 
                  CurvedAnimation(parent: animation, curve: const Interval(0.2, 0.6, curve: Curves.easeIn))
                ),
                child: Padding(
                  padding: EdgeInsets.only(right: 10, left: 10),
                  child: ClipRRect(
                    borderRadius: BorderRadius.circular(10),
                    child: Container(
                      width: double.infinity,
                      height: 175,
                      decoration: BoxDecoration(
                        color: Colors.white
                      ),
                      child: Column(
                        children: [
                          Expanded(
                            flex: 10,
                            child: Container(
                              decoration: BoxDecoration(
                                color: Colors.black,
                              ),
                              width: double.infinity,
                              child: Image.asset("assets/images/tutorial_gif_2.gif")
                            )
                          ),
                          Expanded(
                            flex: 4,
                            child: Container(
                              alignment: Alignment.centerLeft,
                              decoration: BoxDecoration(color: Color.fromARGB(255, 90, 90, 90)),
                              child: Padding(
                                padding: const EdgeInsets.only(left: 8.0),
                                child: Column(
                                  mainAxisAlignment: MainAxisAlignment.center,
                                  crossAxisAlignment: CrossAxisAlignment.start,
                                  children: [
                                    Text("Configure New Widgets", 
                                        textAlign: TextAlign.center,
                                        style: TextStyle(
                                          color: Colors.white,
                                          fontFamily: "Poppins",
                                          fontWeight: FontWeight.bold
                                        ),
                                      ),
                                      Text("Configure however you want and place!", 
                                        textAlign: TextAlign.center,
                                        style: TextStyle(
                                          color: Colors.white,
                                          fontFamily: "Poppins",
                                          fontWeight: FontWeight.normal
                                        ),
                                      ),
                                  ],
                                ),
                              ),
                            )
                          )
                        ],
                      ),
                            
                    ),
                  ),
                ),
              ),
              SlideTransition(
                position: Tween<Offset>(
                  begin: Offset(1, 0), end: Offset(0, 0),
                ).animate( 
                  CurvedAnimation(parent: animation, curve: const Interval(0.6, 1.0, curve: Curves.easeIn))
                ),
                child: Padding(
                  padding: EdgeInsets.only(right: 10, left: 10),
                  child: ClipRRect(
                    borderRadius: BorderRadius.circular(10),
                    child: Container(
                      width: double.infinity,
                      height: 175,
                      decoration: BoxDecoration(
                        color: Colors.white
                      ),
                      child: Column(
                        children: [
                          Expanded(
                            flex: 10,
                            child: Container(
                              decoration: BoxDecoration(
                                color: Colors.black,
                              ),
                              width: double.infinity,
                              child: Image.asset("assets/images/tutorial_gif_3.gif")
                            )
                          ),
                          Expanded(
                            flex: 4,
                            child: Container(
                              alignment: Alignment.centerLeft,
                              decoration: BoxDecoration(color: Color.fromARGB(255, 90, 90, 90)),
                              child: Padding(
                                padding: const EdgeInsets.only(left: 8.0),
                                child: Column(
                                  mainAxisAlignment: MainAxisAlignment.center,
                                  crossAxisAlignment: CrossAxisAlignment.start,
                                  children: [
                                    Text("Edit Placed Widgets", 
                                        textAlign: TextAlign.center,
                                        style: TextStyle(
                                          color: Colors.white,
                                          fontFamily: "Poppins",
                                          fontWeight: FontWeight.bold
                                        ),
                                      ),
                                      Text("1.. 2.. or 3, place how many you want!", 
                                        textAlign: TextAlign.center,
                                        style: TextStyle(
                                          color: Colors.white,
                                          fontFamily: "Poppins",
                                          fontWeight: FontWeight.normal
                                        ),
                                      ),
                                  ],
                                ),
                              ),
                            )
                          )
                        ],
                      ),  
                    ),
                  ),
                ),
              ),
              Expanded(
                flex: 2, 
                child: Container(
                  alignment: Alignment.topCenter,
                  child: TextButton(
                    onPressed: (){
                      
                      if(Navigator.canPop(context)){
                        Navigator.pop(context);
                      } else {
                        Navigator.pushReplacementNamed(context, "/homepage", arguments: HomeArguments(HomeSectionsType.home));
                      }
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