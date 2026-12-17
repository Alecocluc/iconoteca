package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AlignFlexEnd: ImageVector
    get() {
        if (_AlignFlexEnd != null) {
            return _AlignFlexEnd!!
        }
        _AlignFlexEnd = ImageVector.Builder(
            name = "AlignFlexEnd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 820f)
                lineTo(880f, 820f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(430f, 710f)
                lineTo(430f, 140f)
                lineTo(530f, 140f)
                lineTo(530f, 710f)
                lineTo(430f, 710f)
                close()
            }
        }.build()
        return _AlignFlexEnd!!
    }

@Suppress("ObjectPropertyName")
private var _AlignFlexEnd: ImageVector? = null
