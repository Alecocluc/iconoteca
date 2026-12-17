package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MoneyOff: ImageVector
    get() {
        if (_MoneyOff != null) {
            return _MoneyOff!!
        }
        _MoneyOff = ImageVector.Builder(
            name = "MoneyOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(444f, 208f)
                lineTo(444f, 150f)
                quadTo(444f, 137f, 452.5f, 128.5f)
                quadTo(461f, 120f, 474f, 120f)
                quadTo(487f, 120f, 495.5f, 128.5f)
                quadTo(504f, 137f, 504f, 150f)
                lineTo(504f, 207f)
                quadTo(539f, 211f, 568f, 229.5f)
                quadTo(597f, 248f, 617f, 277f)
                quadTo(625f, 288f, 622.5f, 300.5f)
                quadTo(620f, 313f, 609f, 321f)
                quadTo(598f, 329f, 585.5f, 326.5f)
                quadTo(573f, 324f, 565f, 313f)
                quadTo(550f, 290f, 526f, 277.5f)
                quadTo(502f, 265f, 475f, 265f)
                quadTo(455f, 265f, 435f, 270.5f)
                quadTo(415f, 276f, 398f, 288f)
                quadTo(388f, 296f, 376.5f, 293.5f)
                quadTo(365f, 291f, 357f, 281f)
                quadTo(349f, 271f, 351f, 259.5f)
                quadTo(353f, 248f, 363f, 240f)
                quadTo(381f, 227f, 401.5f, 219f)
                quadTo(422f, 211f, 444f, 208f)
                close()
                moveTo(785f, 882f)
                lineTo(614f, 712f)
                quadTo(592f, 733f, 563.5f, 743f)
                quadTo(535f, 753f, 504f, 755f)
                lineTo(504f, 810f)
                quadTo(504f, 823f, 495.5f, 831.5f)
                quadTo(487f, 840f, 474f, 840f)
                quadTo(461f, 840f, 452.5f, 831.5f)
                quadTo(444f, 823f, 444f, 810f)
                lineTo(444f, 754f)
                quadTo(395f, 747f, 360f, 718f)
                quadTo(325f, 689f, 306f, 646f)
                quadTo(301f, 634f, 306.5f, 622.5f)
                quadTo(312f, 611f, 324f, 606f)
                quadTo(336f, 601f, 348f, 606.5f)
                quadTo(360f, 612f, 365f, 624f)
                quadTo(382f, 661f, 410.5f, 679f)
                quadTo(439f, 697f, 480f, 697f)
                quadTo(506f, 697f, 530.5f, 690.5f)
                quadTo(555f, 684f, 570f, 668f)
                lineTo(78f, 176f)
                quadTo(69f, 167f, 69f, 154.5f)
                quadTo(69f, 142f, 78f, 133f)
                quadTo(87f, 124f, 99.5f, 124f)
                quadTo(112f, 124f, 121f, 133f)
                lineTo(828f, 840f)
                quadTo(837f, 849f, 837f, 861f)
                quadTo(837f, 873f, 828f, 882f)
                quadTo(819f, 891f, 806.5f, 891f)
                quadTo(794f, 891f, 785f, 882f)
                close()
            }
        }.build()
        return _MoneyOff!!
    }

@Suppress("ObjectPropertyName")
private var _MoneyOff: ImageVector? = null
