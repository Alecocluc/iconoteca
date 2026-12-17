package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.WifiDevice: ImageVector
    get() {
        if (_WifiDevice != null) {
            return _WifiDevice!!
        }
        _WifiDevice = ImageVector.Builder(
            name = "WifiDevice",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(274f, 780f)
                quadTo(235f, 780f, 207.5f, 752.5f)
                quadTo(180f, 725f, 180f, 686f)
                lineTo(180f, 273f)
                quadTo(180f, 234f, 207.5f, 207f)
                quadTo(235f, 180f, 274f, 180f)
                lineTo(687f, 180f)
                quadTo(725f, 180f, 752.5f, 207.5f)
                quadTo(780f, 235f, 780f, 273f)
                lineTo(780f, 686f)
                quadTo(780f, 725f, 753f, 752.5f)
                quadTo(726f, 780f, 687f, 780f)
                lineTo(274f, 780f)
                close()
                moveTo(274f, 840f)
                lineTo(687f, 840f)
                quadTo(751f, 840f, 795.5f, 795f)
                quadTo(840f, 750f, 840f, 686f)
                lineTo(840f, 273f)
                quadTo(840f, 210f, 795f, 165f)
                quadTo(750f, 120f, 687f, 120f)
                lineTo(274f, 120f)
                quadTo(210f, 120f, 165f, 164.5f)
                quadTo(120f, 209f, 120f, 273f)
                lineTo(120f, 686f)
                quadTo(120f, 750f, 165f, 795f)
                quadTo(210f, 840f, 274f, 840f)
                close()
                moveTo(284f, 449f)
                lineTo(238f, 411f)
                quadTo(283f, 358f, 347f, 331.5f)
                quadTo(411f, 305f, 480f, 305f)
                quadTo(550f, 305f, 614f, 331f)
                quadTo(678f, 357f, 723f, 411f)
                lineTo(677f, 449f)
                quadTo(641f, 406f, 589f, 385.5f)
                quadTo(537f, 365f, 480f, 365f)
                quadTo(423f, 365f, 371.5f, 385.5f)
                quadTo(320f, 406f, 284f, 449f)
                close()
                moveTo(398f, 567f)
                lineTo(354f, 526f)
                quadTo(379f, 500f, 412f, 485f)
                quadTo(445f, 470f, 481f, 470f)
                quadTo(518f, 470f, 551f, 485f)
                quadTo(584f, 500f, 609f, 526f)
                lineTo(564f, 567f)
                quadTo(548f, 550f, 526.5f, 540f)
                quadTo(505f, 530f, 481f, 530f)
                quadTo(457f, 530f, 435.5f, 540f)
                quadTo(414f, 550f, 398f, 567f)
                close()
                moveTo(458.5f, 661.5f)
                quadTo(450f, 653f, 450f, 640f)
                quadTo(450f, 627f, 458.5f, 618.5f)
                quadTo(467f, 610f, 480f, 610f)
                quadTo(493f, 610f, 501.5f, 618.5f)
                quadTo(510f, 627f, 510f, 640f)
                quadTo(510f, 653f, 501.5f, 661.5f)
                quadTo(493f, 670f, 480f, 670f)
                quadTo(467f, 670f, 458.5f, 661.5f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _WifiDevice!!
    }

@Suppress("ObjectPropertyName")
private var _WifiDevice: ImageVector? = null
