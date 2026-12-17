package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SkipNext: ImageVector
    get() {
        if (_SkipNext != null) {
            return _SkipNext!!
        }
        _SkipNext = ImageVector.Builder(
            name = "SkipNext",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(680f, 720f)
                lineTo(680f, 240f)
                lineTo(740f, 240f)
                lineTo(740f, 720f)
                lineTo(680f, 720f)
                close()
                moveTo(220f, 720f)
                lineTo(220f, 240f)
                lineTo(566f, 480f)
                lineTo(220f, 720f)
                close()
                moveTo(280f, 480f)
                close()
                moveTo(280f, 605f)
                lineTo(461f, 480f)
                lineTo(280f, 355f)
                lineTo(280f, 605f)
                close()
            }
        }.build()
        return _SkipNext!!
    }

@Suppress("ObjectPropertyName")
private var _SkipNext: ImageVector? = null
