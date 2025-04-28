import 'package:flutter/material.dart';
import 'package:flutter/services.dart';

class CustomTextInput extends StatefulWidget {
  final TextEditingController defaultTextEditingController;
  final String hintText;
  final Future<void> Function({required String text}) callbackFunction;
  final Future<String?> Function() defaultValueFunction;

  const CustomTextInput({required this.callbackFunction, super.key, required this.defaultValueFunction, required this.defaultTextEditingController, required this.hintText});
  @override
  _CustomTextInputState createState() => _CustomTextInputState();
}

class _CustomTextInputState extends State<CustomTextInput>{
  late TextEditingController _textEditingController;

  @override
  void initState() {
    super.initState();
    _loadDefaultValue();
    _textEditingController = widget.defaultTextEditingController;
  }

  void _loadDefaultValue() async {
    String? defaultValue = await widget.defaultValueFunction();
    setState(() {
      _textEditingController.text = defaultValue ?? "";
    });
}


  @override
  SizedBox build(BuildContext context){

    return SizedBox(
      width: 200,
      child: TextField(
      
        decoration: InputDecoration(
          hintText: widget.hintText
        ),
        style: TextStyle(
          color: Colors.white
        ),
        controller: _textEditingController,
        onChanged: (value){
          widget.callbackFunction(text: value);
        },
      ),
    );
  }
}