import 'package:flutter/material.dart';

class BackgroundRadio extends StatefulWidget {
  final List backgrounds;
  final Future<void> Function({required int backgroundId}) callbackFunction;
  final Future<int> Function() defaultValueFunction;

  const BackgroundRadio({required this.backgrounds, required this.callbackFunction, super.key, required this.defaultValueFunction});
  @override
  _BackgroundRadioState createState() => _BackgroundRadioState();
}

class _BackgroundRadioState extends State<BackgroundRadio>{
  bool _active = false;
  int? _selectedValue;

  @override
  void initState() {
    super.initState();
    _loadDefaultValue();
  }

  void _loadDefaultValue() async {
    int defaultValue = await widget.defaultValueFunction();
    if (_selectedValue == null) {
      if(defaultValue <= widget.backgrounds.length - 1 ){
        setState(() {
          _selectedValue = defaultValue;
        });
      } else {
        setState(() {
          _selectedValue = 0;
        });
      }
    }
  }

  
  @override
  Widget build(BuildContext context){
    
    if(_active == true){
      return Container(
        width: 275,
        height: 225,
        child: SingleChildScrollView(
          child: Column(
              spacing: 8.0,
              children: List.generate(
                widget.backgrounds.length,
                (index) {
                  return Container(
                    child: Row(
                      children: [
                        Container(
                          width: 40,
                          child: Radio<int>(
                              value: index,
                              groupValue: _selectedValue,
                              onChanged: (value) {
                                setState(() {
                                  _selectedValue = value;
                                  _active = false;
                                });
                                widget.callbackFunction(backgroundId: value!);
                              },
                            ),
                          ),
                        Container(
                          width: 200,
                          height: 200,
                          decoration: BoxDecoration(
                            image: DecorationImage(
                              image: AssetImage(widget.backgrounds[index]),
                              fit: BoxFit.cover
                            ),
                          ),
                        )
                      ],
                    ),
                  );
                },
              ),
            ),
        ),
      );
    } else {
      return GestureDetector(
        onTap: () => {_selectedValue != null ? setState(() {_active = true;}) : null},

        child: _selectedValue == null ? 
          SizedBox(
            width: 300,
            height: 300,
          )
          :
          Container(
            width: 300,
            height: 300,
            decoration: BoxDecoration(
              image: DecorationImage(image: AssetImage(widget.backgrounds[_selectedValue!]),
              fit: BoxFit.cover
              )
            ),
          ),
      );
    }
  }
}