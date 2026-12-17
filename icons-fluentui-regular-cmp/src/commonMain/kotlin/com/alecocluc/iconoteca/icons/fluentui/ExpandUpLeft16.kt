package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ExpandUpLeft16: ImageVector
    get() {
        if (_ExpandUpLeft16 != null) {
            return _ExpandUpLeft16!!
        }
        _ExpandUpLeft16 = ImageVector.Builder(
            name = "ExpandUpLeft16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.23f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(4.23f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(3.71f)
                lineToRelative(3.38f, 3.37f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(3.71f, 3f)
                horizontalLineToRelative(3.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                close()
                moveToRelative(5.77f, 2f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(9.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2.23f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineTo(9.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2.23f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(8f)
                verticalLineTo(9.77f)
                curveTo(8f, 8.79f, 8.8f, 8f, 9.77f, 8f)
                horizontalLineTo(13f)
                verticalLineTo(4.5f)
                close()
                moveTo(13f, 9f)
                horizontalLineTo(9.77f)
                arcToRelative(0.77f, 0.77f, 0f, false, false, -0.77f, 0.77f)
                verticalLineTo(13f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _ExpandUpLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _ExpandUpLeft16: ImageVector? = null
