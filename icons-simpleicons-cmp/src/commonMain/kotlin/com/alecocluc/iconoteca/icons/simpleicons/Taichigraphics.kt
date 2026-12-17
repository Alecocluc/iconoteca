package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Taichigraphics: ImageVector
    get() {
        if (_Taichigraphics != null) {
            return _Taichigraphics!!
        }
        _Taichigraphics = ImageVector.Builder(
            name = "Taichigraphics",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.343f, 20.672f)
                arcToRelative(1.94f, 1.94f, 0f, false, false, 1.94f, -1.94f)
                arcToRelative(1.94f, 1.94f, 0f, true, false, -3.88f, 0f)
                arcToRelative(1.94f, 1.94f, 0f, false, false, 1.94f, 1.94f)
                close()
                moveTo(9.058f, 12.796f)
                arcToRelative(6.858f, 6.858f, 0f, true, false, -2.324f, -9.67f)
                curveToRelative(-0.062f, 0.099f, -0.125f, 0.198f, -0.185f, 0.3f)
                curveToRelative(-0.06f, 0.103f, -0.11f, 0.205f, -0.167f, 0.31f)
                arcToRelative(6.858f, 6.858f, 0f, false, false, 2.676f, 9.06f)
                close()
                moveToRelative(0f, -0.003f)
                horizontalLineToRelative(-4.23f)
                lineToRelative(-2.113f, 3.663f)
                lineToRelative(2.114f, 3.667f)
                horizontalLineToRelative(4.229f)
                lineToRelative(2.116f, -3.667f)
                close()
                moveToRelative(0f, 7.33f)
                lineTo(6.82f, 23.999f)
                horizontalLineToRelative(4.48f)
                close()
            }
        }.build()
        return _Taichigraphics!!
    }

@Suppress("ObjectPropertyName")
private var _Taichigraphics: ImageVector? = null
