package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoBluetooth32: ImageVector
    get() {
        if (_VideoBluetooth32 != null) {
            return _VideoBluetooth32!!
        }
        _VideoBluetooth32 = ImageVector.Builder(
            name = "VideoBluetooth32",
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
                verticalLineToRelative(0.2f)
                arcToRelative(2.52f, 2.52f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(-0.2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 8.5f, 6f)
                horizontalLineToRelative(10f)
                arcTo(2.5f, 2.5f, 0f, false, true, 21f, 8.5f)
                verticalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-6.55f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.45f, 2f)
                horizontalLineToRelative(7f)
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
                moveTo(5.7f, 10.29f)
                arcTo(1f, 1f, 0f, false, false, 4f, 11f)
                verticalLineToRelative(5.74f)
                lineToRelative(-1.87f, -1.52f)
                arcToRelative(1f, 1f, 0f, true, false, -1.26f, 1.56f)
                lineTo(3.6f, 19f)
                lineTo(0.87f, 21.22f)
                arcToRelative(1f, 1f, 0f, true, false, 1.26f, 1.56f)
                lineTo(4f, 21.26f)
                verticalLineTo(27f)
                arcToRelative(1f, 1f, 0f, false, false, 1.7f, 0.7f)
                lineToRelative(4.5f, -4.5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.07f, -1.48f)
                lineTo(6.78f, 19f)
                lineToRelative(3.35f, -2.72f)
                arcToRelative(1f, 1f, 0f, false, false, 0.08f, -1.49f)
                lineToRelative(-4.5f, -4.5f)
                close()
                moveTo(8f, 22.58f)
                lineToRelative(-2f, 2f)
                verticalLineToRelative(-3.64f)
                lineToRelative(2f, 1.64f)
                close()
                moveTo(6f, 13.4f)
                lineToRelative(2f, 2.01f)
                lineToRelative(-2f, 1.64f)
                verticalLineTo(13.4f)
                close()
            }
        }.build()
        return _VideoBluetooth32!!
    }

@Suppress("ObjectPropertyName")
private var _VideoBluetooth32: ImageVector? = null
