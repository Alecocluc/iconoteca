package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoBluetooth16: ImageVector
    get() {
        if (_VideoBluetooth16 != null) {
            return _VideoBluetooth16!!
        }
        _VideoBluetooth16 = ImageVector.Builder(
            name = "VideoBluetooth16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                curveToRelative(-0.82f, 0f, -1.54f, 0.4f, -2f, 1f)
                curveToRelative(0.36f, 0f, 0.72f, 0.13f, 1f, 0.38f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1f, -0.38f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-2f)
                curveToRelative(0f, 0.37f, -0.14f, 0.73f, -0.38f, 1f)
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
                horizontalLineToRelative(-4f)
                close()
                moveTo(2f, 7.96f)
                lineTo(0.81f, 7.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.62f, 0.78f)
                lineTo(1.7f, 9f)
                lineTo(0.19f, 10.21f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.62f, 0.78f)
                lineTo(2f, 10.04f)
                verticalLineToRelative(3.46f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.85f, 0.35f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.04f, -0.74f)
                lineTo(3.3f, 9f)
                lineToRelative(2.01f, -1.61f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.04f, -0.74f)
                lineToRelative(-2.5f, -2.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(3.46f)
                close()
                moveToRelative(1f, 2.08f)
                lineToRelative(1.25f, 1f)
                lineTo(3f, 12.3f)
                verticalLineToRelative(-2.25f)
                close()
                moveToRelative(8f, -4.2f)
                lineToRelative(2.6f, -1.8f)
                curveToRelative(0.17f, -0.1f, 0.4f, 0.01f, 0.4f, 0.21f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.2f, -0.23f, 0.32f, -0.4f, 0.2f)
                lineTo(11f, 8.16f)
                verticalLineToRelative(-2.3f)
                close()
                moveTo(4.25f, 6.96f)
                lineTo(3f, 7.96f)
                verticalLineTo(5.71f)
                lineToRelative(1.25f, 1.25f)
                close()
            }
        }.build()
        return _VideoBluetooth16!!
    }

@Suppress("ObjectPropertyName")
private var _VideoBluetooth16: ImageVector? = null
