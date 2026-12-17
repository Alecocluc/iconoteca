package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookArrowClockwise20: ImageVector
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
                moveTo(18f, 2.98f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.8f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 1.7f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -2f, -3.74f)
                verticalLineTo(0.98f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, -0.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                close()
                moveTo(9.02f, 6f)
                arcTo(5.5f, 5.5f, 0f, false, false, 16f, 10.77f)
                verticalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(4.24f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1.22f, 4f)
                close()
            }
        }.build()
        return _BookArrowClockwise20!!
    }

@Suppress("ObjectPropertyName")
private var _BookArrowClockwise20: ImageVector? = null
