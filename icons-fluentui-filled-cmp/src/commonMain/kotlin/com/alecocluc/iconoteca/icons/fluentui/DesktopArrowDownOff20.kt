package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DesktopArrowDownOff20: ImageVector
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
                moveTo(14.5f, 11f)
                curveToRelative(1.33f, 0f, 2.55f, -0.47f, 3.5f, -1.26f)
                verticalLineToRelative(3.76f)
                curveToRelative(0f, 0.64f, -0.4f, 1.2f, -0.97f, 1.4f)
                lineToRelative(-4.15f, -4.14f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 1.62f, 0.24f)
                close()
                moveTo(2.15f, 2.85f)
                curveToRelative(-0.1f, 0.2f, -0.15f, 0.42f, -0.15f, 0.65f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(7f)
                verticalLineToRelative(2f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(13f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(1.3f)
                lineToRelative(2.85f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                close()
                moveToRelative(7.1f, 4.27f)
                lineTo(4.11f, 2f)
                horizontalLineToRelative(6.14f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, -1.02f, 5.12f)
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
