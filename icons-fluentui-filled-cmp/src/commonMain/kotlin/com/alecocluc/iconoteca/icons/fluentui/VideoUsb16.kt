package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoUsb16: ImageVector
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
                moveTo(2f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, -0.99f, 0.26f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 2f)
                horizontalLineToRelative(4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 10f, 4.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 12f)
                horizontalLineTo(6.17f)
                lineToRelative(0.45f, -0.62f)
                arcTo(2f, 2f, 0f, false, false, 7f, 10.21f)
                verticalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, false, -1f, -1.73f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(2f)
                close()
                moveToRelative(11.04f, 6.78f)
                lineTo(10.9f, 9.3f)
                lineToRelative(0.02f, -0.28f)
                verticalLineTo(4.98f)
                curveToRelative(0f, -0.1f, 0f, -0.19f, -0.02f, -0.28f)
                lineToRelative(2.14f, -1.48f)
                curveToRelative(0.82f, -0.57f, 1.96f, 0.02f, 1.96f, 1.03f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 1f, -1.14f, 1.6f, -1.96f, 1.03f)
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
