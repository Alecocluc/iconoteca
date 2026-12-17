package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoUsb28: ImageVector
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
                moveTo(4f, 7.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 7.75f, 4f)
                horizontalLineToRelative(7.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 19f, 7.75f)
                verticalLineToRelative(8.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 15.25f, 20f)
                horizontalLineTo(9.58f)
                lineToRelative(0.16f, -0.28f)
                arcToRelative(2f, 2f, 0f, false, false, 0.26f, -0.98f)
                verticalLineToRelative(-4.17f)
                arcToRelative(2f, 2f, 0f, false, false, -1f, -1.73f)
                verticalLineToRelative(-2f)
                arcTo(2f, 2f, 0f, false, false, 7f, 9f)
                horizontalLineTo(4f)
                verticalLineTo(7.75f)
                close()
                moveToRelative(20.25f, 10.93f)
                lineTo(20f, 15.75f)
                verticalLineToRelative(-7.5f)
                lineToRelative(4.25f, -2.94f)
                curveToRelative(1.16f, -0.8f, 2.75f, 0.03f, 2.75f, 1.44f)
                verticalLineToRelative(10.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.75f, 1.43f)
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
