
import 'dart:async';

import 'package:flutter/material.dart';
import 'package:widgetcraft_app/core/widget_options_pages/shared_components/form/text_input.dart';
import 'package:widgetcraft_app/features/widget_options/services/minecraft_widget_service.dart';

class ServerTextInput extends StatefulWidget {
  final Future<void> Function({required String text}) callbackFunctionServer;
  final Future<String?> Function() defaultValueFunctionServer;
  final Future<void> Function({required String text}) callbackFunctionPort;
  final Future<String?> Function() defaultValueFunctionPort;

  const ServerTextInput({required this.callbackFunctionServer, super.key, required this.defaultValueFunctionServer, required this.callbackFunctionPort, required this.defaultValueFunctionPort});
  
  @override
  _ServerTextInputState createState() => _ServerTextInputState();

}

class _ServerTextInputState extends State<ServerTextInput>{
  final TextEditingController _textEditingControllerServer = TextEditingController();
  final TextEditingController _textEditingControllerPort = TextEditingController();
  int _changesTimer = 3;
  Timer? _timer;
  bool? _pingSuccess;

  @override
  void initState() {
    super.initState();


    _textEditingControllerServer.addListener(() {

      setState(() {
        _pingSuccess = null;
        _changesTimer = 3;
      });
    });

    _textEditingControllerPort.addListener(() {
      setState(() {
        _pingSuccess = null;
        _changesTimer = 3;
      });
    });

    _timer = Timer.periodic(Duration(seconds: 1), (timer) async {
      if(_changesTimer > 0){
        setState(() {
          _changesTimer = _changesTimer - 1;
        });
      } else if(_changesTimer == 0) {
        setState(() {
          _changesTimer = -1;
        });
        widget.callbackFunctionServer(text: _textEditingControllerServer.text);
        widget.callbackFunctionPort(text: _textEditingControllerPort.text);
        bool pingSuccessTemp = await MinecraftWidgetService.pingServer(ip: _textEditingControllerServer.text, port: _textEditingControllerPort.text);
        setState(() {
          _pingSuccess = pingSuccessTemp;
        });
      }
    });
  }

  @override
  void dispose() {
    _timer?.cancel();
    super.dispose();
  }

  Color getBoxColor(){
    if(_pingSuccess == true){
      return Colors.lightGreenAccent;
    } else if(_pingSuccess == false){
      return Colors.redAccent;
    }
    return Colors.grey;
  }


  String getText(){
    if(_pingSuccess == true){
      return "Successfully pinged!";
    } else if(_pingSuccess == false){
      return "Unreachable";
    }
    return "Loading";
  }

  @override
  Widget build(BuildContext context) {
    return SizedBox(
      child: Column(
        crossAxisAlignment: CrossAxisAlignment.center,
        children: [
          Padding(
            padding: const EdgeInsets.only(bottom: 8.0),
            child: Column(
              children: [
                CustomTextInput(
                  callbackFunction: ({required String text}) async {}, 
                  defaultValueFunction: widget.defaultValueFunctionServer, 
                  defaultTextEditingController: _textEditingControllerServer,
                  hintText: "Server Ip",
                ),
                CustomTextInput(
                  callbackFunction: ({required String text}) async {}, 
                  defaultValueFunction: widget.defaultValueFunctionPort, 
                  defaultTextEditingController: _textEditingControllerPort,
                  hintText: "Server Port",
                ),  
              ],
            ),
          ),
          Row(
            mainAxisAlignment: MainAxisAlignment.center,
            spacing: 8.0,
            children: [
              ClipOval(
                child: Container(
                  width: 20,
                  height: 20,
                  decoration: BoxDecoration(
                    color: getBoxColor()
                  ),
                ),
              ),
              Text(getText(),
              style: TextStyle(
                color: Colors.white,
                fontFamily: "Poppins",
                fontWeight: FontWeight.bold,
                fontSize: 16
              ),
                
              )
            ],
          )
        ],
      ),
    );
  }
  
}