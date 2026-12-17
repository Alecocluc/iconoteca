package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoUsb16: ImageVector
    get() {
        if (_VideoUsb16 != null) {
            return _VideoUsb16!!
        }
        _VideoUsb16 = ImageVector.Builder(
            name = "VideoUsb16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 2f)
                curveTo(2.2f, 2f, 1.13f, 3f, 1.01f, 4.26f)
                arcTo(2f, 2f, 0f, false, true, 2f, 4f)
                horizontalLineToRelative(0.09f)
                curveToRelative(0.2f, -0.58f, 0.76f, -1f, 1.41f, -1f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(6.84f)
                arcToRelative(2f, 2f, 0f, false, true, -0.22f, 0.38f)
                lineToRelative(-0.45f, 0.62f)
                horizontalLineTo(8.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11f, 9.5f)
                verticalLineToRelative(-0.13f)
                lineToRelative(2.04f, 1.4f)
                curveToRelative(0.82f, 0.58f, 1.96f, -0.01f, 1.96f, -1.02f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -1f, -1.14f, -1.6f, -1.96f, -1.03f)
                lineTo(11f, 4.62f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8.5f, 2f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(11f, 5.84f)
                lineToRelative(2.6f, -1.8f)
                curveToRelative(0.17f, -0.1f, 0.4f, 0.01f, 0.4f, 0.21f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.2f, -0.23f, 0.32f, -0.4f, 0.2f)
                lineTo(11f, 8.16f)
                verticalLineToRelative(-2.3f)
                close()
                moveTo(1f, 6f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(1.18f)
                curveToRelative(0f, 0.2f, 0.07f, 0.41f, 0.19f, 0.58f)
                lineTo(1.5f, 12.6f)
                verticalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-1.4f)
                lineToRelative(1.3f, -1.8f)
                arcToRelative(1f, 1f, 0f, false, false, 0.2f, -0.6f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
                moveToRelative(3f, 2f)
                horizontalLineTo(2f)
                verticalLineTo(6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _VideoUsb16!!
    }

@Suppress("ObjectPropertyName")
private var _VideoUsb16: ImageVector? = null
