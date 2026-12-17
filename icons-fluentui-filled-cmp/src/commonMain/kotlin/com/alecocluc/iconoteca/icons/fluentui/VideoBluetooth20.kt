package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoBluetooth20: ImageVector
    get() {
        if (_VideoBluetooth20 != null) {
            return _VideoBluetooth20!!
        }
        _VideoBluetooth20 = ImageVector.Builder(
            name = "VideoBluetooth20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6.12f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.18f, -2.17f)
                lineTo(4.9f, 12f)
                lineToRelative(1.04f, -0.83f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.12f, -2.23f)
                lineToRelative(-2.5f, -2.5f)
                arcTo(1.5f, 1.5f, 0f, false, false, 2f, 6.09f)
                verticalLineTo(6f)
                close()
                moveToRelative(3.35f, 8.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.04f, -0.74f)
                lineTo(3.3f, 12f)
                lineToRelative(2.01f, -1.61f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.04f, -0.74f)
                lineToRelative(-2.5f, -2.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 2f, 7.5f)
                verticalLineToRelative(3.46f)
                lineToRelative(-1.19f, -0.95f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.62f, 0.78f)
                lineTo(1.7f, 12f)
                lineTo(0.19f, 13.21f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.62f, 0.78f)
                lineTo(2f, 13.04f)
                verticalLineToRelative(3.46f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.85f, 0.35f)
                lineToRelative(2.5f, -2.5f)
                close()
                moveToRelative(-1.1f, -0.3f)
                lineTo(3f, 15.28f)
                verticalLineToRelative(-2.25f)
                lineToRelative(1.25f, 1f)
                close()
                moveToRelative(11.79f, -0.27f)
                lineTo(14f, 12.37f)
                verticalLineTo(5.63f)
                lineToRelative(2.04f, -1.4f)
                curveToRelative(0.83f, -0.58f, 1.96f, 0.01f, 1.96f, 1.02f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1f, -1.13f, 1.6f, -1.96f, 1.03f)
                close()
                moveTo(3f, 10.96f)
                verticalLineTo(8.71f)
                lineToRelative(1.25f, 1.25f)
                lineToRelative(-1.25f, 1f)
                close()
            }
        }.build()
        return _VideoBluetooth20!!
    }

@Suppress("ObjectPropertyName")
private var _VideoBluetooth20: ImageVector? = null
