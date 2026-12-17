package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoUsb28: ImageVector
    get() {
        if (_VideoUsb28 != null) {
            return _VideoUsb28!!
        }
        _VideoUsb28 = ImageVector.Builder(
            name = "VideoUsb28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.75f, 4f)
                arcTo(3.75f, 3.75f, 0f, false, false, 4f, 7.75f)
                verticalLineTo(9f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(7.75f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(8.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(10f)
                verticalLineToRelative(0.24f)
                arcToRelative(2f, 2f, 0f, false, true, -0.26f, 0.98f)
                lineToRelative(-0.16f, 0.28f)
                horizontalLineToRelative(6.67f)
                arcTo(3.75f, 3.75f, 0f, false, false, 20f, 16.25f)
                verticalLineToRelative(-0.5f)
                lineToRelative(4.25f, 2.93f)
                curveToRelative(1.16f, 0.8f, 2.75f, -0.03f, 2.75f, -1.44f)
                verticalLineTo(6.75f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.75f, -1.44f)
                lineTo(20f, 8.25f)
                verticalLineToRelative(-0.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 16.25f, 4f)
                horizontalLineToRelative(-8.5f)
                close()
                moveTo(20f, 10.07f)
                lineToRelative(5.1f, -3.52f)
                curveToRelative(0.17f, -0.12f, 0.4f, 0f, 0.4f, 0.2f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.2f, -0.23f, 0.31f, -0.4f, 0.2f)
                lineTo(20f, 13.92f)
                verticalLineToRelative(-3.85f)
                close()
                moveTo(2.5f, 21.67f)
                verticalLineTo(24f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-2.33f)
                lineToRelative(1.37f, -2.44f)
                arcToRelative(1f, 1f, 0f, false, false, 0.13f, -0.5f)
                verticalLineToRelative(-4.16f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                verticalLineToRelative(-2.65f)
                arcTo(1f, 1f, 0f, false, false, 7f, 10f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2.57f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(4.17f)
                arcToRelative(1f, 1f, 0f, false, false, 0.13f, 0.49f)
                lineToRelative(1.37f, 2.44f)
                close()
                moveToRelative(1f, -10.17f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2.07f)
                horizontalLineToRelative(-3f)
                verticalLineTo(11.5f)
                close()
            }
        }.build()
        return _VideoUsb28!!
    }

@Suppress("ObjectPropertyName")
private var _VideoUsb28: ImageVector? = null
