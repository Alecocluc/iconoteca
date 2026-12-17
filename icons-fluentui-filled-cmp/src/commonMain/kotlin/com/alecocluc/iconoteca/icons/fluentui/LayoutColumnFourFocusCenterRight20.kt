package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutColumnFourFocusCenterRight20: ImageVector
    get() {
        if (_LayoutColumnFourFocusCenterRight20 != null) {
            return _LayoutColumnFourFocusCenterRight20!!
        }
        _LayoutColumnFourFocusCenterRight20 = ImageVector.Builder(
            name = "LayoutColumnFourFocusCenterRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                close()
                moveToRelative(3f, -2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(0.5f)
                verticalLineTo(4f)
                horizontalLineTo(6f)
                close()
                moveToRelative(4f, 12f)
                verticalLineTo(4f)
                horizontalLineTo(7.5f)
                verticalLineToRelative(12f)
                horizontalLineTo(10f)
                close()
                moveToRelative(3f, 0f)
                horizontalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(12f)
                close()
            }
        }.build()
        return _LayoutColumnFourFocusCenterRight20!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnFourFocusCenterRight20: ImageVector? = null
