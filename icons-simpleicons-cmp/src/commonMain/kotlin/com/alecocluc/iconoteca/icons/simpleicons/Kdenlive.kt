package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Kdenlive: ImageVector
    get() {
        if (_Kdenlive != null) {
            return _Kdenlive!!
        }
        _Kdenlive = ImageVector.Builder(
            name = "Kdenlive",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(8.727f, 1.554f)
                lineToRelative(2.727f, 4.334f)
                verticalLineToRelative(16.558f)
                horizontalLineToRelative(1.091f)
                verticalLineTo(5.889f)
                lineToRelative(2.728f, -4.335f)
                close()
                moveToRelative(-6f, 4.948f)
                verticalLineTo(9.8f)
                horizontalLineToRelative(7.091f)
                curveToRelative(0.003f, -0.83f, 0f, -1.672f, -0.006f, -2.498f)
                curveToRelative(0f, -0.383f, -0.356f, -0.732f, -0.718f, -0.8f)
                horizontalLineTo(2.727f)
                close()
                moveToRelative(12.303f, 0.001f)
                curveToRelative(-0.402f, 0.024f, -0.835f, 0.41f, -0.834f, 0.837f)
                lineToRelative(-0.014f, 12.619f)
                curveToRelative(0f, 0.57f, 0.767f, 1.065f, 1.207f, 0.727f)
                lineToRelative(8.28f, -6.331f)
                curveToRelative(0.441f, -0.335f, 0.44f, -1.12f, 0f, -1.455f)
                lineToRelative(-8.265f, -6.287f)
                arcToRelative(0.553f, 0.553f, 0f, false, false, -0.374f, -0.11f)
                close()
                moveTo(-0.001f, 12f)
                verticalLineToRelative(3.299f)
                horizontalLineToRelative(9.818f)
                verticalLineTo(12f)
                close()
                moveToRelative(4.363f, 5.497f)
                verticalLineToRelative(3.3f)
                horizontalLineToRelative(5.455f)
                verticalLineToRelative(-3.3f)
                close()
            }
        }.build()
        return _Kdenlive!!
    }

@Suppress("ObjectPropertyName")
private var _Kdenlive: ImageVector? = null
