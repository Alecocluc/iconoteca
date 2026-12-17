package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FormatColorText: ImageVector
    get() {
        if (_FormatColorText != null) {
            return _FormatColorText!!
        }
        _FormatColorText = ImageVector.Builder(
            name = "FormatColorText",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(110f, 960f)
                quadTo(97f, 960f, 88.5f, 951.5f)
                quadTo(80f, 943f, 80f, 930f)
                lineTo(80f, 830f)
                quadTo(80f, 817f, 88.5f, 808.5f)
                quadTo(97f, 800f, 110f, 800f)
                lineTo(850f, 800f)
                quadTo(863f, 800f, 871.5f, 808.5f)
                quadTo(880f, 817f, 880f, 830f)
                lineTo(880f, 930f)
                quadTo(880f, 943f, 871.5f, 951.5f)
                quadTo(863f, 960f, 850f, 960f)
                lineTo(110f, 960f)
                close()
                moveTo(271f, 680f)
                quadTo(252f, 680f, 242f, 664.5f)
                quadTo(232f, 649f, 239f, 632f)
                lineTo(431f, 144f)
                quadTo(436f, 133f, 445f, 126.5f)
                quadTo(454f, 120f, 465f, 120f)
                lineTo(495f, 120f)
                quadTo(506f, 120f, 515f, 126.5f)
                quadTo(524f, 133f, 529f, 144f)
                lineTo(721f, 633f)
                quadTo(728f, 650f, 717.5f, 665f)
                quadTo(707f, 680f, 689f, 680f)
                quadTo(678f, 680f, 669f, 674f)
                quadTo(660f, 668f, 656f, 657f)
                lineTo(608f, 530f)
                lineTo(352f, 530f)
                lineTo(303f, 658f)
                quadTo(299f, 668f, 290.5f, 674f)
                quadTo(282f, 680f, 271f, 680f)
                close()
                moveTo(376f, 466f)
                lineTo(584f, 466f)
                lineTo(482f, 195f)
                lineTo(478f, 195f)
                lineTo(376f, 466f)
                close()
            }
        }.build()
        return _FormatColorText!!
    }

@Suppress("ObjectPropertyName")
private var _FormatColorText: ImageVector? = null
