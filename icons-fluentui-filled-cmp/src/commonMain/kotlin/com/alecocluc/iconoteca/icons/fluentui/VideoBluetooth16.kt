package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoBluetooth16: ImageVector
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
                moveTo(3.56f, 3.44f)
                arcTo(1.5f, 1.5f, 0f, false, false, 2.5f, 3f)
                curveToRelative(0.46f, -0.6f, 1.18f, -1f, 2f, -1f)
                horizontalLineToRelative(4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 11f, 4.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 8.5f, 12f)
                horizontalLineTo(6.12f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.18f, -2.17f)
                lineTo(4.9f, 9f)
                lineToRelative(1.04f, -0.83f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.12f, -2.23f)
                lineToRelative(-2.5f, -2.5f)
                close()
                moveToRelative(10.48f, 7.34f)
                lineTo(11.9f, 9.3f)
                lineToRelative(0.02f, -0.28f)
                verticalLineTo(4.98f)
                curveToRelative(0f, -0.1f, 0f, -0.19f, -0.02f, -0.28f)
                lineToRelative(2.14f, -1.48f)
                curveToRelative(0.82f, -0.57f, 1.96f, 0.02f, 1.96f, 1.03f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 1f, -1.14f, 1.6f, -1.96f, 1.03f)
                close()
                moveTo(2.3f, 4.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.54f, 0.1f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.04f, 0.75f)
                lineTo(3.3f, 9f)
                lineToRelative(2.01f, 1.61f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.04f, 0.74f)
                lineToRelative(-2.5f, 2.5f)
                arcTo(0.5f, 0.5f, 0f, false, true, 2f, 13.5f)
                verticalLineToRelative(-3.46f)
                lineToRelative(-1.19f, 0.95f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.62f, -0.78f)
                lineTo(1.7f, 9f)
                lineTo(0.19f, 7.79f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.62f, -0.78f)
                lineTo(2f, 7.96f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.2f, 0.12f, -0.38f, 0.3f, -0.46f)
                close()
                moveTo(3f, 12.29f)
                lineToRelative(1.25f, -1.25f)
                lineToRelative(-1.25f, -1f)
                verticalLineToRelative(2.25f)
                close()
                moveToRelative(1.25f, -5.33f)
                lineTo(3f, 5.7f)
                verticalLineToRelative(2.25f)
                lineToRelative(1.25f, -1f)
                close()
            }
        }.build()
        return _VideoBluetooth16!!
    }

@Suppress("ObjectPropertyName")
private var _VideoBluetooth16: ImageVector? = null
