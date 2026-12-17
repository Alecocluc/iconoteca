package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.DirectionsBus: ImageVector
    get() {
        if (_DirectionsBus != null) {
            return _DirectionsBus!!
        }
        _DirectionsBus = ImageVector.Builder(
            name = "DirectionsBus",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(302f, 758f)
                lineTo(302f, 797f)
                quadTo(302f, 814.92f, 289.44f, 827.46f)
                quadTo(276.88f, 840f, 258.94f, 840f)
                quadTo(241f, 840f, 228.5f, 827.46f)
                quadTo(216f, 814.92f, 216f, 797f)
                lineTo(216f, 729f)
                quadTo(187f, 713f, 173.5f, 683f)
                quadTo(160f, 653f, 160f, 619f)
                lineTo(160f, 222f)
                quadTo(160f, 148.34f, 236.5f, 114.17f)
                quadTo(313f, 80f, 481f, 80f)
                quadTo(647f, 80f, 723.5f, 114f)
                quadTo(800f, 148f, 800f, 222f)
                lineTo(800f, 619f)
                quadTo(800f, 653f, 786.5f, 683f)
                quadTo(773f, 713f, 744f, 729f)
                lineTo(744f, 797f)
                quadTo(744f, 814.92f, 731.44f, 827.46f)
                quadTo(718.88f, 840f, 700.94f, 840f)
                quadTo(683f, 840f, 670.5f, 827.46f)
                quadTo(658f, 814.92f, 658f, 797f)
                lineTo(658f, 758f)
                lineTo(302f, 758f)
                close()
                moveTo(220f, 429f)
                lineTo(740f, 429f)
                lineTo(740f, 256f)
                lineTo(220f, 256f)
                lineTo(220f, 429f)
                close()
                moveTo(365f, 631.94f)
                quadTo(381f, 615.88f, 381f, 592.94f)
                quadTo(381f, 570f, 364.94f, 554f)
                quadTo(348.88f, 538f, 325.94f, 538f)
                quadTo(303f, 538f, 287f, 554.06f)
                quadTo(271f, 570.12f, 271f, 593.06f)
                quadTo(271f, 616f, 287.06f, 632f)
                quadTo(303.12f, 648f, 326.06f, 648f)
                quadTo(349f, 648f, 365f, 631.94f)
                close()
                moveTo(673f, 631.94f)
                quadTo(689f, 615.88f, 689f, 592.94f)
                quadTo(689f, 570f, 672.94f, 554f)
                quadTo(656.88f, 538f, 633.94f, 538f)
                quadTo(611f, 538f, 595f, 554.06f)
                quadTo(579f, 570.12f, 579f, 593.06f)
                quadTo(579f, 616f, 595.06f, 632f)
                quadTo(611.12f, 648f, 634.06f, 648f)
                quadTo(657f, 648f, 673f, 631.94f)
                close()
            }
        }.build()
        return _DirectionsBus!!
    }

@Suppress("ObjectPropertyName")
private var _DirectionsBus: ImageVector? = null
