package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoBluetooth20: ImageVector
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
                moveTo(5f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(0.09f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(6.5f)
                curveToRelative(0f, 0.37f, -0.14f, 0.73f, -0.38f, 1f)
                horizontalLineTo(10f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-0.32f)
                lineToRelative(3.04f, 2.1f)
                curveToRelative(0.83f, 0.57f, 1.96f, -0.03f, 1.96f, -1.03f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -1f, -1.13f, -1.6f, -1.96f, -1.03f)
                lineTo(13f, 6.32f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(5f)
                close()
                moveToRelative(-3f, 7.96f)
                lineToRelative(-1.19f, -0.95f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.62f, 0.78f)
                lineTo(1.7f, 12f)
                lineTo(0.19f, 13.21f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.62f, 0.78f)
                lineTo(2f, 13.04f)
                verticalLineToRelative(3.46f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.85f, 0.35f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.04f, -0.74f)
                lineTo(3.3f, 12f)
                lineToRelative(2.01f, -1.61f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.04f, -0.74f)
                lineToRelative(-2.5f, -2.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 2f, 7.5f)
                verticalLineToRelative(3.46f)
                close()
                moveToRelative(2.25f, 3.08f)
                lineTo(3f, 15.3f)
                verticalLineToRelative(-2.25f)
                lineToRelative(1.25f, 1f)
                close()
                moveTo(13f, 7.54f)
                lineToRelative(3.6f, -2.5f)
                curveToRelative(0.17f, -0.1f, 0.4f, 0.01f, 0.4f, 0.21f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.2f, -0.23f, 0.32f, -0.4f, 0.2f)
                lineTo(13f, 10.46f)
                verticalLineTo(7.54f)
                close()
                moveTo(4.25f, 9.96f)
                lineToRelative(-1.25f, 1f)
                verticalLineTo(8.71f)
                lineToRelative(1.25f, 1.25f)
                close()
            }
        }.build()
        return _VideoBluetooth20!!
    }

@Suppress("ObjectPropertyName")
private var _VideoBluetooth20: ImageVector? = null
