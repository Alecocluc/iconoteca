package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoUsb24: ImageVector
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
                moveTo(6.25f, 4f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 7.25f)
                verticalLineTo(8f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, true, -0.33f, 1.05f)
                lineToRelative(-0.3f, 0.45f)
                horizontalLineToRelative(5.38f)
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
                moveToRelative(3f, -7f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(12f)
                horizontalLineToRelative(2f)
                close()
            }
        }.build()
        return _VideoUsb24!!
    }

@Suppress("ObjectPropertyName")
private var _VideoUsb24: ImageVector? = null
