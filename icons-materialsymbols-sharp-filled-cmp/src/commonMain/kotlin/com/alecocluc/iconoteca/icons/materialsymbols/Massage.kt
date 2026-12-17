package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Massage: ImageVector
    get() {
        if (_Massage != null) {
            return _Massage!!
        }
        _Massage = ImageVector.Builder(
            name = "Massage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 533f)
                lineTo(80f, 195f)
                lineTo(319f, 79f)
                lineTo(404f, 201f)
                lineTo(668f, 201f)
                lineTo(960f, 480f)
                lineTo(884f, 556f)
                lineTo(529f, 369f)
                lineTo(425f, 361f)
                lineTo(420f, 421f)
                lineTo(512f, 427f)
                lineTo(639f, 494f)
                lineTo(600f, 574f)
                lineTo(224f, 533f)
                close()
                moveTo(127f, 840f)
                lineTo(110f, 782f)
                lineTo(314f, 731f)
                quadTo(392f, 711f, 469.5f, 695.5f)
                quadTo(547f, 680f, 628f, 680f)
                quadTo(703f, 680f, 771.5f, 708.5f)
                quadTo(840f, 737f, 897f, 787f)
                lineTo(856f, 831f)
                quadTo(809f, 787f, 750.5f, 763.5f)
                quadTo(692f, 740f, 629f, 740f)
                quadTo(549f, 740f, 472.5f, 756f)
                quadTo(396f, 772f, 319f, 791f)
                lineTo(127f, 840f)
                close()
            }
        }.build()
        return _Massage!!
    }

@Suppress("ObjectPropertyName")
private var _Massage: ImageVector? = null
