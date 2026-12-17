package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoUsb32: ImageVector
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
                moveTo(8.5f, 4f)
                arcTo(4.5f, 4.5f, 0f, false, false, 4f, 8.5f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                arcTo(2.5f, 2.5f, 0f, false, true, 8.5f, 6f)
                horizontalLineToRelative(10f)
                arcTo(2.5f, 2.5f, 0f, false, true, 21f, 8.5f)
                verticalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-6.22f)
                lineToRelative(-0.1f, 0.22f)
                lineTo(11.3f, 24f)
                horizontalLineToRelative(7.2f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-0.49f)
                lineToRelative(4.47f, 3.09f)
                arcTo(2.25f, 2.25f, 0f, false, false, 31f, 20.25f)
                verticalLineTo(7.75f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.53f, -1.85f)
                lineTo(23f, 9f)
                verticalLineTo(8.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 18.5f, 4f)
                horizontalLineToRelative(-10f)
                close()
                moveTo(23f, 11.42f)
                lineToRelative(5.6f, -3.87f)
                curveToRelative(0.17f, -0.12f, 0.4f, 0f, 0.4f, 0.2f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.2f, -0.23f, 0.32f, -0.4f, 0.2f)
                lineTo(23f, 16.58f)
                verticalLineToRelative(-5.16f)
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
