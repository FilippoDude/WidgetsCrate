import 'package:flutter/material.dart';
import 'package:flutter_svg/flutter_svg.dart';
import 'package:google_mobile_ads/google_mobile_ads.dart';
import 'package:hive_flutter/hive_flutter.dart';
import 'package:widgetcraft_app/features/home/models/home_args.dart';

class MyBannerAdWidget extends StatefulWidget {
  const MyBannerAdWidget({super.key});
  @override
  _MyBannerAdWidgetState createState() => _MyBannerAdWidgetState();
}

class _MyBannerAdWidgetState extends State<MyBannerAdWidget> {
  BannerAd? _bannerAd;

  @override
  void initState() {
    super.initState();

    _bannerAd = BannerAd(
      size: AdSize.banner,
      adUnitId: 'ca-app-pub-1637515828295968/4504964594', // TEST ID
      listener: BannerAdListener(
        onAdLoaded: (_) => setState(() {}),
        onAdFailedToLoad: (ad, error) {
          ad.dispose();
        },
      ),
      request: const AdRequest(),
    )..load();
  }

  @override
  Widget build(BuildContext context) {
    if (_bannerAd == null) {
      return SizedBox.shrink();
    }
    return Container(
      width: _bannerAd!.size.width.toDouble(),
      height: _bannerAd!.size.height.toDouble(),
      child: AdWidget(ad: _bannerAd!),
    );
  }

  @override
  void dispose() {
    _bannerAd?.dispose();
    super.dispose();
  }
}

class Navbar extends StatefulWidget {
  final Animation<double>? animation;
  final HomeArguments currentPage;
  const Navbar({super.key, this.animation, required this.currentPage});

  @override
  _NavbarState createState() => _NavbarState();
}

class _NavbarState extends State<Navbar> {
  @override
  Widget build(BuildContext context) {
    return Positioned(
      left: 0,
      right: 0,
      bottom: 6,
      child: Column(
        spacing: 8,
        children: [
          MyBannerAdWidget(),
          FractionallySizedBox(
            widthFactor: 0.4,
            alignment: Alignment.center,
            child: Container(
              decoration: BoxDecoration(
                boxShadow: [
                  BoxShadow(
                    color: Color(0xFF242038),
                    blurRadius: 4.0,
                    spreadRadius: 2.0,
                    offset: Offset(1, 1),
                  ),
                ],
              ),
              child: ClipRRect(
                borderRadius: BorderRadius.circular(5),
                child: Container(
                  alignment: Alignment.center,
                  height: 50,
                  decoration: BoxDecoration(color: Color(0xFF242038)),
                  child: Flex(
                    mainAxisAlignment: MainAxisAlignment.center,
                    crossAxisAlignment: CrossAxisAlignment.center,
                    direction: Axis.horizontal,
                    children: [
                      Flexible(
                        flex: 1,
                        fit: FlexFit.tight,
                        child: GestureDetector(
                          onTap: () {
                            if (widget.currentPage.section !=
                                HomeSectionsType.home) {
                              Navigator.pushReplacementNamed(
                                context,
                                "/homepage",
                              );
                            }
                          },
                          child: Container(
                            decoration: BoxDecoration(
                              color: Colors.transparent,
                            ), // If not it does not detect clicks...
                            child: Column(
                              mainAxisAlignment: MainAxisAlignment.center,
                              children: [
                                widget.currentPage.section !=
                                        HomeSectionsType.home
                                    ? SvgPicture.asset(
                                      "assets/icons/Shop.svg",
                                      colorFilter: ColorFilter.mode(
                                        Color(0xFF8D86C9),
                                        BlendMode.srcIn,
                                      ),
                                    )
                                    : SvgPicture.asset("assets/icons/Shop.svg"),
                              ],
                            ),
                          ),
                        ),
                      ),
                      Flexible(
                        flex: 1,
                        fit: FlexFit.tight,
                        child: GestureDetector(
                          onTap: () {
                            if (widget.currentPage.section !=
                                HomeSectionsType.activeWidgets) {
                              Navigator.pushReplacementNamed(
                                context,
                                "/homepage",
                                arguments: HomeArguments(
                                  HomeSectionsType.activeWidgets,
                                ),
                              );
                            }
                          },
                          child: Container(
                            decoration: BoxDecoration(
                              color: Colors.transparent,
                            ), // If not it does not detect clicks...
                            child: Column(
                              mainAxisAlignment: MainAxisAlignment.center,
                              children: [
                                widget.currentPage.section !=
                                        HomeSectionsType.activeWidgets
                                    ? SvgPicture.asset(
                                      "assets/icons/Widget.svg",
                                      colorFilter: ColorFilter.mode(
                                        Color(0xFF8D86C9),
                                        BlendMode.srcIn,
                                      ),
                                    )
                                    : SvgPicture.asset(
                                      "assets/icons/Widget.svg",
                                    ),
                              ],
                            ),
                          ),
                        ),
                      ),
                    ],
                  ),
                ),
              ),
            ),
          ),
        ],
      ),
    );
  }
}


/*class CircleClipperLeft extends CustomClipper<Path> {
  @override
  Path getClip(Size size) {
    Path path = Path();

    path.addRect(Rect.fromLTWH(0, 0, size.width, size.height));

    // Define the circle's center and radius
    double radius = size.width / 1;  

    // Create a circular mask
    Path circlePath = Path();
    circlePath.addOval(Rect.fromCircle(center: Offset(0, 0), radius: radius));

    path = Path.combine(PathOperation.difference, path, circlePath);

    path.close();
    return path;
  }

  @override
  bool shouldReclip(CustomClipper<Path> oldClipper) {
    return false;
  }
}
class CircleClipperRight extends CustomClipper<Path> {
  @override
  Path getClip(Size size) {
    Path path = Path();

    path.addRect(Rect.fromLTWH(0, 0, size.width, size.height));

    // Define the circle's center and radius
    double radius = size.width / 1;  

    // Create a circular mask
    Path circlePath = Path();
    circlePath.addOval(Rect.fromCircle(center: Offset(size.width, 0), radius: radius));

    path = Path.combine(PathOperation.difference, path, circlePath);

    path.close();
    return path;
  }

  @override
  bool shouldReclip(CustomClipper<Path> oldClipper) {
    return false;
  }
}*/