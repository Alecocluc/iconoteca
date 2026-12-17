package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TextUp: ImageVector
    get() {
        if (_TextUp != null) {
            return _TextUp!!
        }
        _TextUp = ImageVector.Builder(
            name = "TextUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 760f)
                lineTo(440f, 700f)
                lineTo(840f, 700f)
                lineTo(840f, 760f)
                lineTo(440f, 760f)
                close()
                moveTo(610f, 600f)
                lineTo(610f, 314f)
                lineTo(536f, 388f)
                lineTo(494f, 346f)
                lineTo(640f, 200f)
                lineTo(786f, 346f)
                lineTo(744f, 388f)
                lineTo(670f, 314f)
                lineTo(670f, 600f)
                lineTo(610f, 600f)
                close()
                moveTo(120f, 600f)
                lineTo(267f, 240f)
                lineTo(309f, 240f)
                lineTo(456f, 600f)
                lineTo(412f, 600f)
                lineTo(373f, 500f)
                lineTo(203f, 500f)
                lineTo(164f, 600f)
                lineTo(120f, 600f)
                close()
                moveTo(217f, 464f)
                lineTo(359f, 464f)
                lineTo(290f, 286f)
                lineTo(286f, 286f)
                lineTo(217f, 464f)
                close()
            }
        }.build()
        return _TextUp!!
    }

@Suppress("ObjectPropertyName")
private var _TextUp: ImageVector? = null
