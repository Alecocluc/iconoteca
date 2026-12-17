package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DesktopArrowDownOff20: ImageVector
    get() {
        if (_DesktopArrowDownOff20 != null) {
            return _DesktopArrowDownOff20!!
        }
        _DesktopArrowDownOff20 = ImageVector.Builder(
            name = "DesktopArrowDownOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4.85f, 2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.15f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(15f, 6.29f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2.8f)
                lineToRelative(-1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                close()
                moveTo(17f, 13f)
                verticalLineToRelative(-2.6f)
                curveToRelative(0.36f, -0.18f, 0.7f, -0.4f, 1f, -0.66f)
                verticalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, true, -1.1f, 1.78f)
                lineToRelative(-0.79f, -0.79f)
                arcTo(1f, 1f, 0f, false, false, 17f, 13f)
                close()
                moveToRelative(-3.7f, 1f)
                lineTo(3.02f, 3.74f)
                arcTo(1f, 1f, 0f, false, false, 3f, 4f)
                verticalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(9.3f)
                close()
                moveToRelative(1f, 1f)
                horizontalLineTo(13f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, 0.28f, -1.02f)
                lineToRelative(-0.13f, -0.13f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(14.29f, 15f)
                close()
                moveTo(9.6f, 3f)
                horizontalLineTo(5.12f)
                lineToRelative(-1f, -1f)
                horizontalLineToRelative(6.14f)
                curveToRelative(-0.26f, 0.3f, -0.48f, 0.64f, -0.66f, 1f)
                close()
                moveTo(8f, 15f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-2f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _DesktopArrowDownOff20!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopArrowDownOff20: ImageVector? = null
