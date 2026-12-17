package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Googleslides: ImageVector
    get() {
        if (_Googleslides != null) {
            return _Googleslides!!
        }
        _Googleslides = ImageVector.Builder(
            name = "Googleslides",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.09f, 15.273f)
                horizontalLineTo(7.91f)
                verticalLineToRelative(-4.637f)
                horizontalLineToRelative(8.18f)
                verticalLineToRelative(4.637f)
                close()
                moveToRelative(1.728f, -8.523f)
                horizontalLineToRelative(2.91f)
                verticalLineToRelative(15.614f)
                curveToRelative(0f, 0.904f, -0.733f, 1.636f, -1.637f, 1.636f)
                horizontalLineTo(4.909f)
                arcToRelative(1.636f, 1.636f, 0f, false, true, -1.636f, -1.636f)
                verticalLineTo(1.636f)
                curveTo(3.273f, 0.732f, 4.005f, 0f, 4.909f, 0f)
                horizontalLineToRelative(9.068f)
                verticalLineToRelative(6.75f)
                horizontalLineToRelative(3.841f)
                close()
                moveToRelative(-0.363f, 2.523f)
                horizontalLineTo(6.545f)
                verticalLineToRelative(7.363f)
                horizontalLineToRelative(10.91f)
                verticalLineTo(9.273f)
                close()
                moveToRelative(-2.728f, -5.979f)
                verticalLineTo(6f)
                horizontalLineToRelative(6.001f)
                lineToRelative(-6f, -6f)
                verticalLineToRelative(3.294f)
                close()
            }
        }.build()
        return _Googleslides!!
    }

@Suppress("ObjectPropertyName")
private var _Googleslides: ImageVector? = null
