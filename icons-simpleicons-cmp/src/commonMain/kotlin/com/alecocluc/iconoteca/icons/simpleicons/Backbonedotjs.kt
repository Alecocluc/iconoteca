package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Backbonedotjs: ImageVector
    get() {
        if (_Backbonedotjs != null) {
            return _Backbonedotjs!!
        }
        _Backbonedotjs = ImageVector.Builder(
            name = "Backbonedotjs",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.34f, 0f)
                verticalLineToRelative(10.45f)
                lineToRelative(3.2f, -1.83f)
                verticalLineTo(5.27f)
                lineToRelative(2.93f, 1.67f)
                lineToRelative(3.01f, -1.72f)
                lineTo(2.34f, 0f)
                close()
                moveToRelative(19.31f, 0f)
                lineTo(12.5f, 5.22f)
                lineToRelative(3.02f, 1.73f)
                lineToRelative(2.94f, -1.68f)
                verticalLineToRelative(3.35f)
                lineToRelative(3.2f, 1.83f)
                verticalLineTo(0f)
                horizontalLineToRelative(-0.01f)
                close()
                moveToRelative(-9.9f, 5.64f)
                lineToRelative(-9.4f, 5.38f)
                verticalLineTo(24f)
                lineToRelative(9.4f, -5.36f)
                verticalLineToRelative(-3.76f)
                lineToRelative(-6.21f, 3.56f)
                verticalLineToRelative(-5.5f)
                lineToRelative(6.21f, -3.54f)
                verticalLineTo(5.64f)
                close()
                moveToRelative(0.5f, 0f)
                verticalLineTo(9.4f)
                lineToRelative(6.22f, 3.54f)
                verticalLineToRelative(5.5f)
                lineToRelative(-6.22f, -3.56f)
                verticalLineToRelative(3.76f)
                lineTo(21.66f, 24f)
                verticalLineTo(11.02f)
                lineToRelative(-9.41f, -5.38f)
                close()
                moveTo(7.7f, 12.3f)
                lineToRelative(-1.65f, 0.94f)
                verticalLineToRelative(1.86f)
                lineToRelative(2.17f, 1.24f)
                lineToRelative(3.28f, -1.87f)
                lineToRelative(-3.8f, -2.17f)
                close()
                moveToRelative(8.61f, 0f)
                lineToRelative(-3.8f, 2.16f)
                lineToRelative(3.28f, 1.88f)
                lineToRelative(2.17f, -1.24f)
                verticalLineToRelative(-1.86f)
                lineToRelative(-1.65f, -0.94f)
                close()
            }
        }.build()
        return _Backbonedotjs!!
    }

@Suppress("ObjectPropertyName")
private var _Backbonedotjs: ImageVector? = null
