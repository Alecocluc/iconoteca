package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClockToolbox20: ImageVector
    get() {
        if (_ClockToolbox20 != null) {
            return _ClockToolbox20!!
        }
        _ClockToolbox20 = ImageVector.Builder(
            name = "ClockToolbox20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 1f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, 16f)
                verticalLineToRelative(-3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.04f, -2.46f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 9f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.56f, 0f, -1.07f, 0.18f, -1.49f, 0.49f)
                arcTo(8f, 8f, 0f, false, true, 11f, 1f)
                close()
                moveToRelative(-0.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(5.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, 0.41f)
                horizontalLineToRelative(3.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.09f, -1f)
                horizontalLineTo(11f)
                verticalLineTo(4.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.41f)
                close()
                moveTo(3f, 12f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(15f)
                horizontalLineTo(8f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(0.5f)
                horizontalLineTo(4f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(0.5f)
                horizontalLineTo(1f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineTo(3f)
                close()
                moveToRelative(1f, -0.5f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
                moveTo(8f, 16f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-6f)
                arcTo(1.5f, 1.5f, 0f, false, true, 1f, 17.5f)
                verticalLineTo(16f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(16f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(16f)
                close()
            }
        }.build()
        return _ClockToolbox20!!
    }

@Suppress("ObjectPropertyName")
private var _ClockToolbox20: ImageVector? = null
