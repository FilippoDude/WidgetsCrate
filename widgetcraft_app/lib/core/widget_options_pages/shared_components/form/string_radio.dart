import 'package:flutter/material.dart';

class StringRadio extends StatefulWidget {
  final List buttons;
  final Future<void> Function({required String selectedString})
  callbackFunction;
  final Future<String> Function() defaultValueFunction;

  const StringRadio({
    required this.buttons,
    required this.callbackFunction,
    super.key,
    required this.defaultValueFunction,
  });
  @override
  _StringRadioState createState() => _StringRadioState();
}

class _StringRadioState extends State<StringRadio> {
  bool _active = false;
  String? _selectedValue;

  @override
  void initState() {
    super.initState();
    _loadDefaultValue();
  }

  void _loadDefaultValue() async {
    String defaultValue = await widget.defaultValueFunction();
    if (_selectedValue == null) {
      if (widget.buttons.contains(defaultValue)) {
        setState(() {
          _selectedValue = defaultValue;
        });
      } else {
        setState(() {
          _selectedValue = widget.buttons[0];
        });
      }
    }
  }

  @override
  Widget build(BuildContext context) {
    // Radio logic
    if (_active == true) {
      return Container(
        height: 60,
        width: 100,
        alignment: Alignment.center,
        child: SingleChildScrollView(
          child: Column(
            children: List.generate(widget.buttons.length, (index) {
              return Container(
                height: 24,
                child: Row(
                  children: [
                    Container(
                      width: 40,
                      child: Radio<String>(
                        value: widget.buttons[index],
                        groupValue: _selectedValue,
                        onChanged: (value) {
                          setState(() {
                            _selectedValue = value;
                            _active = false;
                          });
                          widget.callbackFunction(selectedString: value!);
                        },
                      ),
                    ),
                    Text(
                      widget.buttons[index].toString(),
                      style: TextStyle(color: Colors.white),
                    ),
                  ],
                ),
              );
            }),
          ),
        ),
      );
    } else {
      // Closed Radio Button
      return GestureDetector(
        onTap:
            () => {
              _selectedValue != null
                  ? setState(() {
                    _active = true;
                  })
                  : null,
            },
        child: Container(
          height: 40,
          width: 60,
          alignment: Alignment.center,
          decoration: BoxDecoration(color: Colors.transparent),
          child: Text(
            _selectedValue == null ? "..." : _selectedValue.toString(),
            style: TextStyle(color: Colors.white),
          ),
        ),
      );
    }
  }
}
