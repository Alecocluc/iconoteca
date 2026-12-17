package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoUsb24: ImageVector
    get() {
        if (_VideoUsb24 != null) {
            return _VideoUsb24!!
        }
        _VideoUsb24 = ImageVector.Builder(
            name = "VideoUsb24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 7.25f)
                curveTo(3f, 5.45f, 4.46f, 4f, 6.25f, 4f)
                horizontalLineToRelative(6.5f)
                curveTo(14.55f, 4f, 16f, 5.46f, 16f, 7.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(8.37f)
                lineToRelative(0.3f, -0.45f)
                arcToRelative(2f, 2f, 0f, false, false, 0.33f, -1.1f)
                verticalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, false, -1f, -1.73f)
                verticalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.75f)
                close()
                moveToRelative(17.26f, 9.44f)
                lineTo(17f, 14.44f)
                verticalLineTo(7.56f)
                lineToRelative(3.26f, -2.25f)
                curveToRelative(1.16f, -0.8f, 2.74f, 0.03f, 2.74f, 1.44f)
                verticalLineToRelative(8.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.74f, 1.44f)
                close()
                moveTo(2.5f, 19f)
                lineToRelative(-1.34f, -2.04f)
                arcTo(1f, 1f, 0f, false, true, 1f, 16.4f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                verticalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3.44f)
                arcToRelative(1f, 1f, 0f, false, true, -0.17f, 0.55f)
                lineTo(6.5f, 19f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(3f, -8.5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(12f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _VideoUsb24!!
    }

@Suppress("ObjectPropertyName")
private var _VideoUsb24: ImageVector? = null
