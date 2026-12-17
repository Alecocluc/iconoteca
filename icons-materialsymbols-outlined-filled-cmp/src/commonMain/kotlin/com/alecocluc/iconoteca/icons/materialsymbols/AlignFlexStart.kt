package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AlignFlexStart: ImageVector
    get() {
        if (_AlignFlexStart != null) {
            return _AlignFlexStart!!
        }
        _AlignFlexStart = ImageVector.Builder(
            name = "AlignFlexStart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 140f)
                lineTo(80f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 140f)
                lineTo(80f, 140f)
                close()
                moveTo(430f, 820f)
                lineTo(430f, 250f)
                lineTo(530f, 250f)
                lineTo(530f, 820f)
                lineTo(430f, 820f)
                close()
            }
        }.build()
        return _AlignFlexStart!!
    }

@Suppress("ObjectPropertyName")
private var _AlignFlexStart: ImageVector? = null
