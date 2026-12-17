package com.alecocluc.iconoteca.icons.heroicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Heroicons.Mini.Italic: ImageVector
    get() {
        if (_Italic != null) {
            return _Italic!!
        }
        _Italic = ImageVector.Builder(
            name = "Italic",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 8.75f, 2f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.215f)
                lineToRelative(-4.483f, 13f)
                horizontalLineToRelative(2.698f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.215f)
                lineToRelative(4.483f, -13f)
                horizontalLineTo(8.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 8f, 2.75f)
                close()
            }
        }.build()
        return _Italic!!
    }

@Suppress("ObjectPropertyName")
private var _Italic: ImageVector? = null
