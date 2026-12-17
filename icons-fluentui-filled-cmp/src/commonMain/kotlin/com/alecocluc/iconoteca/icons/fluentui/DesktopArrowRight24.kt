package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DesktopArrowRight24: ImageVector
    get() {
        if (_DesktopArrowRight24 != null) {
            return _DesktopArrowRight24!!
        }
        _DesktopArrowRight24 = ImageVector.Builder(
            name = "DesktopArrowRight24",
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
                moveTo(14.5f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4.8f)
                lineToRelative(-1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(19.29f, 6f)
                horizontalLineTo(14.5f)
                close()
                moveToRelative(3f, 7f)
                curveToRelative(1.75f, 0f, 3.33f, -0.69f, 4.5f, -1.8f)
                verticalLineToRelative(4.55f)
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
                arcToRelative(6.5f, 6.5f, 0f, false, false, 5.48f, 10f)
                close()
                moveTo(14f, 18f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(4f)
                verticalLineTo(18f)
                close()
            }
        }.build()
        return _DesktopArrowRight24!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopArrowRight24: ImageVector? = null
