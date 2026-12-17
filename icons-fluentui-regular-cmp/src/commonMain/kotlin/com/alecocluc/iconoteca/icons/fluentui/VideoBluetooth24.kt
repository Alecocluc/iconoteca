package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoBluetooth24: ImageVector
    get() {
        if (_VideoBluetooth24 != null) {
            return _VideoBluetooth24!!
        }
        _VideoBluetooth24 = ImageVector.Builder(
            name = "VideoBluetooth24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 4f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 7.25f)
                verticalLineToRelative(0.77f)
                curveToRelative(0.55f, -0.08f, 1.1f, 0.1f, 1.5f, 0.5f)
                verticalLineTo(7.26f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(7.93f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -0.24f, 1.5f)
                horizontalLineToRelative(6.06f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-0.31f)
                lineToRelative(3.26f, 2.25f)
                curveToRelative(1.16f, 0.8f, 2.74f, -0.03f, 2.74f, -1.44f)
                verticalLineToRelative(-8.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.74f, -1.44f)
                lineTo(17f, 7.56f)
                verticalLineToRelative(-0.31f)
                curveTo(17f, 5.45f, 15.54f, 4f, 13.75f, 4f)
                horizontalLineToRelative(-7.5f)
                close()
                moveTo(17f, 9.38f)
                lineToRelative(4.11f, -2.83f)
                curveToRelative(0.17f, -0.12f, 0.4f, 0f, 0.4f, 0.2f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.2f, -0.23f, 0.32f, -0.4f, 0.2f)
                lineTo(17f, 12.62f)
                verticalLineTo(9.38f)
                close()
                moveTo(3.8f, 9.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.3f, 0.51f)
                verticalLineToRelative(3.07f)
                lineToRelative(-0.76f, -0.64f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.98f, 1.14f)
                lineTo(2.5f, 14.8f)
                verticalLineToRelative(0.42f)
                lineTo(0.76f, 16.68f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.98f, 1.14f)
                lineToRelative(0.76f, -0.64f)
                verticalLineToRelative(3.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.3f, 0.5f)
                lineToRelative(3f, -3.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.06f, -1.08f)
                lineTo(5.06f, 15f)
                lineToRelative(1.68f, -1.43f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.06f, -1.08f)
                lineToRelative(-3f, -3.25f)
                close()
                moveToRelative(1.37f, 7.83f)
                lineTo(4f, 18.33f)
                verticalLineToRelative(-2.26f)
                lineToRelative(1.17f, 1f)
                close()
                moveTo(4f, 11.67f)
                lineToRelative(1.17f, 1.26f)
                lineToRelative(-1.17f, 1f)
                verticalLineToRelative(-2.26f)
                close()
            }
        }.build()
        return _VideoBluetooth24!!
    }

@Suppress("ObjectPropertyName")
private var _VideoBluetooth24: ImageVector? = null
