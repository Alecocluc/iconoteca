package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DesktopEdit24: ImageVector
    get() {
        if (_DesktopEdit24 != null) {
            return _DesktopEdit24!!
        }
        _DesktopEdit24 = ImageVector.Builder(
            name = "DesktopEdit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19.1f, 1.67f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.35f, 0.35f, -0.6f, 0.78f, -0.7f, 1.25f)
                lineToRelative(-0.47f, 1.83f)
                curveToRelative(-0.2f, 0.8f, 0.53f, 1.52f, 1.32f, 1.32f)
                lineToRelative(1.83f, -0.46f)
                curveToRelative(0.47f, -0.12f, 0.9f, -0.36f, 1.25f, -0.7f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(2.29f, 2.29f, 0f, false, false, -3.23f, -3.24f)
                close()
                moveToRelative(-6.61f, 5.2f)
                lineTo(16.36f, 3f)
                horizontalLineTo(4.1f)
                arcTo(2.25f, 2.25f, 0f, false, false, 2f, 5.25f)
                verticalLineToRelative(10.66f)
                arcTo(2.25f, 2.25f, 0f, false, false, 4.26f, 18f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(2.49f)
                horizontalLineTo(6.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(10.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                horizontalLineTo(15.5f)
                verticalLineTo(18f)
                horizontalLineToRelative(4.4f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 2.1f, -2.25f)
                verticalLineToRelative(-9.1f)
                lineToRelative(-4.86f, 4.86f)
                curveToRelative(-0.48f, 0.47f, -1.07f, 0.8f, -1.72f, 0.97f)
                lineToRelative(-1.83f, 0.46f)
                curveToRelative(-1.52f, 0.38f, -2.9f, -1f, -2.53f, -2.53f)
                lineToRelative(0.46f, -1.83f)
                curveToRelative(0.16f, -0.65f, 0.5f, -1.24f, 0.97f, -1.72f)
                close()
                moveTo(13.99f, 18f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(-4f)
                verticalLineTo(18f)
                horizontalLineToRelative(4f)
                close()
            }
        }.build()
        return _DesktopEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopEdit24: ImageVector? = null
