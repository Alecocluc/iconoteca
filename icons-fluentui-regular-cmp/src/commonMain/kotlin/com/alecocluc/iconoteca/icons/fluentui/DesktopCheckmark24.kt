package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DesktopCheckmark24: ImageVector
    get() {
        if (_DesktopCheckmark24 != null) {
            return _DesktopCheckmark24!!
        }
        _DesktopCheckmark24 = ImageVector.Builder(
            name = "DesktopCheckmark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-2.15f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(16.5f, 7.79f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
                moveToRelative(-0.35f, 11.6f)
                verticalLineToRelative(-3.48f)
                arcToRelative(6.52f, 6.52f, 0f, false, false, 1.5f, -1.08f)
                verticalLineToRelative(4.56f)
                curveToRelative(0f, 1.2f, -0.93f, 2.17f, -2.1f, 2.25f)
                horizontalLineToRelative(-4.4f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineTo(8.5f)
                verticalLineTo(18f)
                horizontalLineTo(4.25f)
                curveToRelative(-1.2f, 0f, -2.17f, -0.92f, -2.24f, -2.1f)
                lineTo(2f, 15.76f)
                verticalLineTo(5.25f)
                curveToRelative(0f, -1.2f, 0.93f, -2.17f, 2.1f, -2.25f)
                horizontalLineToRelative(7.92f)
                curveToRelative(-0.3f, 0.46f, -0.53f, 0.97f, -0.7f, 1.5f)
                horizontalLineTo(4.24f)
                curveToRelative(-0.38f, 0f, -0.7f, 0.28f, -0.74f, 0.65f)
                lineToRelative(-0.01f, 0.1f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.38f, 0.28f, 0.7f, 0.65f, 0.74f)
                lineToRelative(0.1f, 0.01f)
                horizontalLineToRelative(15.5f)
                curveToRelative(0.38f, 0f, 0.7f, -0.28f, 0.74f, -0.65f)
                verticalLineToRelative(-0.1f)
                close()
                moveTo(14f, 18f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(4f)
                verticalLineTo(18f)
                close()
            }
        }.build()
        return _DesktopCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopCheckmark24: ImageVector? = null
