package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoUsb32: ImageVector
    get() {
        if (_VideoUsb32 != null) {
            return _VideoUsb32!!
        }
        _VideoUsb32 = ImageVector.Builder(
            name = "VideoUsb32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 8.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 8.5f, 4f)
                horizontalLineToRelative(9f)
                arcTo(4.5f, 4.5f, 0f, false, true, 22f, 8.5f)
                verticalLineToRelative(11f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-6.2f)
                lineToRelative(0.88f, -1.78f)
                arcToRelative(3f, 3f, 0f, false, false, 0.32f, -1.34f)
                verticalLineTo(16.5f)
                arcToRelative(3f, 3f, 0f, false, false, -1f, -2.24f)
                verticalLineTo(12.5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(4f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(27f, -0.75f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.53f, -1.85f)
                lineTo(23.5f, 8.64f)
                verticalLineToRelative(10.72f)
                lineToRelative(3.97f, 2.74f)
                arcTo(2.25f, 2.25f, 0f, false, false, 31f, 20.25f)
                verticalLineTo(7.75f)
                close()
                moveTo(3.5f, 11f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(2.59f)
                curveToRelative(-0.58f, 0.2f, -1f, 0.76f, -1f, 1.41f)
                verticalLineToRelative(4.38f)
                curveToRelative(0f, 0.23f, 0.05f, 0.46f, 0.16f, 0.67f)
                lineTo(3f, 25.24f)
                verticalLineToRelative(2.26f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-2.26f)
                lineToRelative(1.84f, -3.69f)
                curveToRelative(0.1f, -0.2f, 0.16f, -0.44f, 0.16f, -0.67f)
                verticalLineTo(16.5f)
                curveToRelative(0f, -0.65f, -0.42f, -1.2f, -1f, -1.41f)
                verticalLineTo(12.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(8f, 15f)
                horizontalLineTo(4f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _VideoUsb32!!
    }

@Suppress("ObjectPropertyName")
private var _VideoUsb32: ImageVector? = null
