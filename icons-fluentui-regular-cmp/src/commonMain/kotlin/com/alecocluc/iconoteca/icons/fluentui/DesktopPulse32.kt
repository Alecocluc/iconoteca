package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DesktopPulse32: ImageVector
    get() {
        if (_DesktopPulse32 != null) {
            return _DesktopPulse32!!
        }
        _DesktopPulse32 = ImageVector.Builder(
            name = "DesktopPulse32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 6.25f)
                verticalLineToRelative(7.25f)
                horizontalLineToRelative(2f)
                verticalLineTo(6.25f)
                curveTo(4f, 5.56f, 4.56f, 5f, 5.25f, 5f)
                horizontalLineToRelative(21.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(7.25f)
                horizontalLineToRelative(2f)
                verticalLineTo(6.25f)
                curveTo(30f, 4.45f, 28.54f, 3f, 26.75f, 3f)
                horizontalLineTo(5.25f)
                close()
                moveTo(2f, 21.75f)
                verticalLineTo(18.5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3.25f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(21.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(18.5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3.25f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-6.74f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-2f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 21.75f)
                close()
                moveTo(18f, 25f)
                horizontalLineToRelative(-3.99f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-2f)
                close()
                moveTo(13.96f, 7.68f)
                arcToRelative(1f, 1f, 0f, false, false, -1.89f, -0.03f)
                lineTo(9.31f, 15f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, false, 0.94f, -0.65f)
                lineToRelative(2f, -5.35f)
                lineToRelative(3.11f, 9.32f)
                arcToRelative(1f, 1f, 0f, false, false, 1.87f, 0.08f)
                lineToRelative(2.7f, -6.16f)
                lineToRelative(1.26f, 2.25f)
                arcToRelative(1f, 1f, 0f, false, false, 0.87f, 0.51f)
                horizontalLineTo(29f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-5.67f)
                lineToRelative(-1.96f, -3.49f)
                arcToRelative(1f, 1f, 0f, false, false, -1.79f, 0.09f)
                lineToRelative(-2.45f, 5.62f)
                lineToRelative(-3.18f, -9.54f)
                close()
            }
        }.build()
        return _DesktopPulse32!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopPulse32: ImageVector? = null
