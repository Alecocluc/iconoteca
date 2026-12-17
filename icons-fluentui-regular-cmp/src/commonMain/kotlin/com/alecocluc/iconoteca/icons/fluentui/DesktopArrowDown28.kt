package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DesktopArrowDown28: ImageVector
    get() {
        if (_DesktopArrowDown28 != null) {
            return _DesktopArrowDown28!!
        }
        _DesktopArrowDown28 = ImageVector.Builder(
            name = "DesktopArrowDown28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(27f, 7.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-6f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(6.8f)
                lineToRelative(-2.15f, -2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.15f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(21f, 10.29f)
                verticalLineTo(3.5f)
                close()
                moveToRelative(3.5f, 15.25f)
                verticalLineToRelative(-4.9f)
                arcTo(7.54f, 7.54f, 0f, false, false, 26f, 12.6f)
                verticalLineToRelative(6.15f)
                curveTo(26f, 20f, 25f, 21f, 23.75f, 21f)
                horizontalLineTo(18f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(1.75f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                curveToRelative(0f, 0.38f, -0.28f, 0.7f, -0.65f, 0.74f)
                lineToRelative(-0.1f, 0.01f)
                horizontalLineTo(8.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineTo(10f)
                verticalLineTo(21f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 21f, 2f, 20f, 2f, 18.75f)
                verticalLineTo(5.25f)
                curveTo(2f, 4.01f, 3f, 3f, 4.25f, 3f)
                horizontalLineTo(14.5f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -0.88f, 1.5f)
                horizontalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 0.42f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(19.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.33f, 0.75f, -0.75f)
                close()
                moveToRelative(-8f, 2.25f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(5f)
                verticalLineTo(21f)
                close()
            }
        }.build()
        return _DesktopArrowDown28!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopArrowDown28: ImageVector? = null
