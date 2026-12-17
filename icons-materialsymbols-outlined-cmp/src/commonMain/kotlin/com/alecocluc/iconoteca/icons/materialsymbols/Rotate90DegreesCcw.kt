package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Rotate90DegreesCcw: ImageVector
    get() {
        if (_Rotate90DegreesCcw != null) {
            return _Rotate90DegreesCcw!!
        }
        _Rotate90DegreesCcw = ImageVector.Builder(
            name = "Rotate90DegreesCcw",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(524f, 880f)
                quadTo(461f, 880f, 400f, 861.5f)
                quadTo(339f, 843f, 292f, 803f)
                lineTo(334f, 759f)
                quadTo(376f, 792f, 423f, 806f)
                quadTo(470f, 820f, 524f, 820f)
                quadTo(646f, 820f, 733f, 733f)
                quadTo(820f, 646f, 820f, 524f)
                quadTo(820f, 402f, 733f, 315f)
                quadTo(646f, 228f, 524f, 228f)
                lineTo(482f, 228f)
                lineTo(566f, 312f)
                lineTo(522f, 356f)
                lineTo(364f, 198f)
                lineTo(522f, 40f)
                lineTo(566f, 84f)
                lineTo(482f, 168f)
                lineTo(524f, 168f)
                quadTo(670f, 168f, 775f, 273f)
                quadTo(880f, 378f, 880f, 524f)
                quadTo(880f, 597f, 851.5f, 661.5f)
                quadTo(823f, 726f, 774.5f, 774.5f)
                quadTo(726f, 823f, 661.5f, 851.5f)
                quadTo(597f, 880f, 524f, 880f)
                close()
                moveTo(262f, 740f)
                lineTo(40f, 518f)
                lineTo(262f, 296f)
                lineTo(484f, 518f)
                lineTo(262f, 740f)
                close()
                moveTo(262f, 658f)
                lineTo(398f, 522f)
                lineTo(262f, 386f)
                lineTo(126f, 522f)
                lineTo(262f, 658f)
                close()
                moveTo(262f, 522f)
                close()
            }
        }.build()
        return _Rotate90DegreesCcw!!
    }

@Suppress("ObjectPropertyName")
private var _Rotate90DegreesCcw: ImageVector? = null
