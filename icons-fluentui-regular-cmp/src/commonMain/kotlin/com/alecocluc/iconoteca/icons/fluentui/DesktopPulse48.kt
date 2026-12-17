package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DesktopPulse48: ImageVector
    get() {
        if (_DesktopPulse48 != null) {
            return _DesktopPulse48!!
        }
        _DesktopPulse48 = ImageVector.Builder(
            name = "DesktopPulse48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.25f, 5f)
                arcTo(4.25f, 4.25f, 0f, false, false, 4f, 9.25f)
                verticalLineToRelative(9.05f)
                lineToRelative(0.25f, -0.01f)
                horizontalLineTo(6.5f)
                verticalLineTo(9.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(31.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(9.04f)
                horizontalLineTo(44f)
                verticalLineTo(9.26f)
                curveTo(44f, 6.9f, 42.1f, 5f, 39.75f, 5f)
                horizontalLineTo(8.25f)
                close()
                moveTo(4f, 32.75f)
                verticalLineToRelative(-6.97f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(6.97f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(31.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-6.96f)
                horizontalLineTo(44f)
                verticalLineToRelative(6.96f)
                curveTo(44f, 35.1f, 42.1f, 37f, 39.75f, 37f)
                horizontalLineTo(31f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(2.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-19.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineTo(17f)
                verticalLineTo(37f)
                horizontalLineTo(8.25f)
                arcTo(4.25f, 4.25f, 0f, false, true, 4f, 32.75f)
                close()
                moveTo(28.5f, 37f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(9f)
                verticalLineTo(37f)
                close()
                moveToRelative(-9.56f, -26.13f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.37f, -0.04f)
                lineTo(12.94f, 21f)
                horizontalLineTo(5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(8.57f)
                curveToRelative(0.53f, 0f, 1f, -0.33f, 1.18f, -0.83f)
                lineToRelative(2.69f, -7.52f)
                lineToRelative(5.12f, 15.98f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.32f, 0.15f)
                lineToRelative(5.81f, -12.45f)
                lineToRelative(1.65f, 3.9f)
                curveToRelative(0.2f, 0.47f, 0.65f, 0.77f, 1.15f, 0.77f)
                horizontalLineToRelative(9.01f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-8.18f)
                lineToRelative(-2.42f, -5.74f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.28f, -0.04f)
                lineToRelative(-5.65f, 12.11f)
                lineToRelative(-5.28f, -16.46f)
                close()
            }
        }.build()
        return _DesktopPulse48!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopPulse48: ImageVector? = null
