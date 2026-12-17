package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoUsb20: ImageVector
    get() {
        if (_VideoUsb20 != null) {
            return _VideoUsb20!!
        }
        _VideoUsb20 = ImageVector.Builder(
            name = "VideoUsb20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(7.17f)
                lineToRelative(0.45f, -0.62f)
                arcTo(2f, 2f, 0f, false, false, 8f, 13.21f)
                verticalLineTo(11f)
                arcToRelative(2f, 2f, 0f, false, false, -1f, -1.73f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(3f)
                close()
                moveToRelative(14.04f, 7.78f)
                lineTo(15f, 12.37f)
                verticalLineTo(5.63f)
                lineToRelative(2.04f, -1.4f)
                curveToRelative(0.83f, -0.58f, 1.96f, 0.01f, 1.96f, 1.02f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1f, -1.13f, 1.6f, -1.96f, 1.03f)
                close()
                moveTo(2f, 8f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2.18f)
                curveToRelative(0f, 0.2f, 0.07f, 0.41f, 0.19f, 0.58f)
                lineTo(2.5f, 15.6f)
                verticalLineTo(17f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-1.4f)
                lineToRelative(1.3f, -1.8f)
                arcToRelative(1f, 1f, 0f, false, false, 0.2f, -0.6f)
                verticalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
                moveToRelative(3f, 2f)
                horizontalLineTo(3f)
                verticalLineTo(8f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _VideoUsb20!!
    }

@Suppress("ObjectPropertyName")
private var _VideoUsb20: ImageVector? = null
