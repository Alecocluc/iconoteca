package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookArrowClockwise20: ImageVector
    get() {
        if (_BookArrowClockwise20 != null) {
            return _BookArrowClockwise20!!
        }
        _BookArrowClockwise20 = ImageVector.Builder(
            name = "BookArrowClockwise20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 3.48f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(0.76f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 2f, 3.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -1.7f, -3f)
                horizontalLineToRelative(-0.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(-1.5f, 7.3f)
                curveToRelative(-0.32f, 0.08f, -0.66f, 0.15f, -1f, 0.18f)
                verticalLineTo(15f)
                horizontalLineTo(5f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3.59f)
                curveToRelative(0.18f, -0.36f, 0.4f, -0.7f, 0.65f, -1f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-4.23f)
                close()
            }
        }.build()
        return _BookArrowClockwise20!!
    }

@Suppress("ObjectPropertyName")
private var _BookArrowClockwise20: ImageVector? = null
