package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CallMerge: ImageVector
    get() {
        if (_CallMerge != null) {
            return _CallMerge!!
        }
        _CallMerge = ImageVector.Builder(
            name = "CallMerge",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(272f, 800f)
                lineTo(230f, 757f)
                lineTo(448f, 539f)
                lineTo(448f, 236f)
                lineTo(326f, 358f)
                lineTo(283f, 315f)
                lineTo(478f, 120f)
                lineTo(673f, 315f)
                lineTo(630f, 358f)
                lineTo(508f, 236f)
                lineTo(508f, 564f)
                lineTo(272f, 800f)
                close()
                moveTo(681f, 800f)
                lineTo(519f, 638f)
                lineTo(562f, 595f)
                lineTo(724f, 757f)
                lineTo(681f, 800f)
                close()
            }
        }.build()
        return _CallMerge!!
    }

@Suppress("ObjectPropertyName")
private var _CallMerge: ImageVector? = null
