package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Rotate90DegreesCw: ImageVector
    get() {
        if (_Rotate90DegreesCw != null) {
            return _Rotate90DegreesCw!!
        }
        _Rotate90DegreesCw = ImageVector.Builder(
            name = "Rotate90DegreesCw",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(436f, 880f)
                quadTo(363f, 880f, 298.5f, 851.5f)
                quadTo(234f, 823f, 185.5f, 774.5f)
                quadTo(137f, 726f, 108.5f, 661.5f)
                quadTo(80f, 597f, 80f, 524f)
                quadTo(80f, 378f, 185f, 273f)
                quadTo(290f, 168f, 436f, 168f)
                lineTo(478f, 168f)
                lineTo(394f, 84f)
                lineTo(438f, 40f)
                lineTo(596f, 198f)
                lineTo(438f, 356f)
                lineTo(394f, 312f)
                lineTo(478f, 228f)
                lineTo(436f, 228f)
                quadTo(314f, 228f, 227f, 315f)
                quadTo(140f, 402f, 140f, 524f)
                quadTo(140f, 646f, 227f, 733f)
                quadTo(314f, 820f, 436f, 820f)
                quadTo(490f, 820f, 537f, 806f)
                quadTo(584f, 792f, 626f, 759f)
                lineTo(668f, 803f)
                quadTo(621f, 843f, 560f, 861.5f)
                quadTo(499f, 880f, 436f, 880f)
                close()
                moveTo(698f, 740f)
                lineTo(476f, 518f)
                lineTo(698f, 296f)
                lineTo(920f, 518f)
                lineTo(698f, 740f)
                close()
                moveTo(698f, 658f)
                lineTo(834f, 522f)
                lineTo(698f, 386f)
                lineTo(562f, 522f)
                lineTo(698f, 658f)
                close()
                moveTo(698f, 522f)
                close()
            }
        }.build()
        return _Rotate90DegreesCw!!
    }

@Suppress("ObjectPropertyName")
private var _Rotate90DegreesCw: ImageVector? = null
