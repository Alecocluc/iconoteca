package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LineStartArrow: ImageVector
    get() {
        if (_LineStartArrow != null) {
            return _LineStartArrow!!
        }
        _LineStartArrow = ImageVector.Builder(
            name = "LineStartArrow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(520f, 760f)
                lineTo(80f, 480f)
                lineTo(520f, 200f)
                lineTo(520f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 510f)
                lineTo(520f, 510f)
                lineTo(520f, 760f)
                close()
                moveTo(460f, 651f)
                lineTo(460f, 309f)
                lineTo(192f, 480f)
                lineTo(460f, 651f)
                close()
                moveTo(460f, 480f)
                close()
            }
        }.build()
        return _LineStartArrow!!
    }

@Suppress("ObjectPropertyName")
private var _LineStartArrow: ImageVector? = null
