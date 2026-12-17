package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DesktopPulse20: ImageVector
    get() {
        if (_DesktopPulse20 != null) {
            return _DesktopPulse20!!
        }
        _DesktopPulse20 = ImageVector.Builder(
            name = "DesktopPulse20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-2.57f)
                lineToRelative(-1.09f, -2.17f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.68f, 0f)
                lineTo(10.32f, 8.5f)
                lineTo(8.93f, 4.05f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.82f, -0.1f)
                lineTo(4.49f, 8f)
                horizontalLineTo(2f)
                verticalLineTo(4f)
                close()
                moveToRelative(12.5f, 7f)
                horizontalLineTo(18f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.4f, -0.94f)
                lineToRelative(0.43f, -1.09f)
                lineToRelative(1.24f, 3.98f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.77f, 0.22f)
                lineTo(13f, 9.85f)
                lineToRelative(0.16f, 0.32f)
                curveToRelative(0.25f, 0.5f, 0.77f, 0.83f, 1.34f, 0.83f)
                close()
                moveTo(12f, 17f)
                verticalLineToRelative(-2f)
                horizontalLineTo(8f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4f)
                close()
                moveTo(7.98f, 4.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.94f, -0.04f)
                lineTo(5.16f, 9f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.47f, -0.31f)
                lineToRelative(1.47f, -3.7f)
                lineToRelative(2.08f, 6.66f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.93f, 0.07f)
                lineTo(13f, 7.62f)
                lineToRelative(1.05f, 2.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, 0.28f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2.7f)
                lineToRelative(-1.35f, -2.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.9f, 0f)
                lineToRelative(-2.44f, 4.89f)
                lineToRelative(-2.13f, -6.82f)
                close()
            }
        }.build()
        return _DesktopPulse20!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopPulse20: ImageVector? = null
