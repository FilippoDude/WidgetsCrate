import 'dart:io';
import 'package:http/http.dart' as http;
import 'dart:convert';

class MinecraftWidgetService {
  static Future<bool> pingServer({required String ip, required String port}) async {
    try{
      final url = Uri.parse('https://widgetcraftappapi.filippodude.cc/widgets/minecraft_ping');
      
      final response = await http.post(
        url,
        headers: {
          'Content-Type': 'application/json',
        },
        body: jsonEncode({
          'serverIp': ip,
          'serverPort': port,
        }),
      );

      if (response.statusCode == 200) {
        return true;
      }
      return false;
    } catch (e){
      return false;
    }
  }
}
