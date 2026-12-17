package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Balance: ImageVector
    get() {
        if (_Balance != null) {
            return _Balance!!
        }
        _Balance = ImageVector.Builder(
            name = "Balance",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(110f, 840f)
                quadTo(97f, 840f, 88.5f, 831.5f)
                quadTo(80f, 823f, 80f, 810f)
                quadTo(80f, 797f, 88.5f, 788.5f)
                quadTo(97f, 780f, 110f, 780f)
                lineTo(450f, 780f)
                lineTo(450f, 296f)
                quadTo(424f, 287f, 403.5f, 266.5f)
                quadTo(383f, 246f, 374f, 220f)
                lineTo(215f, 220f)
                lineTo(333f, 505f)
                quadTo(337f, 513f, 337.5f, 522f)
                quadTo(338f, 531f, 336f, 540f)
                quadTo(327f, 585f, 290f, 607.5f)
                quadTo(253f, 630f, 210f, 630f)
                quadTo(167f, 630f, 130f, 607.5f)
                quadTo(93f, 585f, 84f, 540f)
                quadTo(82f, 531f, 82.5f, 522f)
                quadTo(83f, 513f, 87f, 505f)
                lineTo(205f, 220f)
                lineTo(150f, 220f)
                quadTo(137f, 220f, 128.5f, 211.5f)
                quadTo(120f, 203f, 120f, 190f)
                quadTo(120f, 177f, 128.5f, 168.5f)
                quadTo(137f, 160f, 150f, 160f)
                lineTo(374f, 160f)
                quadTo(386f, 125f, 415f, 102.5f)
                quadTo(444f, 80f, 480f, 80f)
                quadTo(516f, 80f, 545f, 102.5f)
                quadTo(574f, 125f, 586f, 160f)
                lineTo(810f, 160f)
                quadTo(823f, 160f, 831.5f, 168.5f)
                quadTo(840f, 177f, 840f, 190f)
                quadTo(840f, 203f, 831.5f, 211.5f)
                quadTo(823f, 220f, 810f, 220f)
                lineTo(755f, 220f)
                lineTo(873f, 505f)
                quadTo(877f, 513f, 877.5f, 522f)
                quadTo(878f, 531f, 876f, 540f)
                quadTo(867f, 585f, 830f, 607.5f)
                quadTo(793f, 630f, 750f, 630f)
                quadTo(707f, 630f, 670f, 607.5f)
                quadTo(633f, 585f, 624f, 540f)
                quadTo(622f, 531f, 622.5f, 522f)
                quadTo(623f, 513f, 627f, 505f)
                lineTo(745f, 220f)
                lineTo(586f, 220f)
                quadTo(577f, 246f, 556.5f, 266.5f)
                quadTo(536f, 287f, 510f, 296f)
                lineTo(510f, 780f)
                lineTo(850f, 780f)
                quadTo(863f, 780f, 871.5f, 788.5f)
                quadTo(880f, 797f, 880f, 810f)
                quadTo(880f, 823f, 871.5f, 831.5f)
                quadTo(863f, 840f, 850f, 840f)
                lineTo(110f, 840f)
                close()
                moveTo(675f, 520f)
                lineTo(825f, 520f)
                lineTo(750f, 336f)
                lineTo(675f, 520f)
                close()
                moveTo(135f, 520f)
                lineTo(285f, 520f)
                lineTo(210f, 336f)
                lineTo(135f, 520f)
                close()
                moveTo(480f, 240f)
                quadTo(501f, 240f, 515.5f, 225f)
                quadTo(530f, 210f, 530f, 190f)
                quadTo(530f, 169f, 515.5f, 154.5f)
                quadTo(501f, 140f, 480f, 140f)
                quadTo(460f, 140f, 445f, 154.5f)
                quadTo(430f, 169f, 430f, 190f)
                quadTo(430f, 210f, 445f, 225f)
                quadTo(460f, 240f, 480f, 240f)
                close()
            }
        }.build()
        return _Balance!!
    }

@Suppress("ObjectPropertyName")
private var _Balance: ImageVector? = null
