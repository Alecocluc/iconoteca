package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LinkSquare20: ImageVector
    get() {
        if (_LinkSquare20 != null) {
            return _LinkSquare20!!
        }
        _LinkSquare20 = ImageVector.Builder(
            name = "LinkSquare20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 3f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 10.5f)
                verticalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 13f, 4.5f)
                verticalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(9f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(5f, 4f)
                horizontalLineTo(11f)
                verticalLineToRelative(1f)
                horizontalLineTo(9.5f)
                curveTo(8.67f, 8f, 8f, 8.67f, 8f, 9.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(14f)
                verticalLineTo(7f)
                horizontalLineToRelative(1.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 9.5f)
                verticalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7f, 15.5f)
                verticalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.5f, 7f)
                close()
            }
        }.build()
        return _LinkSquare20!!
    }

@Suppress("ObjectPropertyName")
private var _LinkSquare20: ImageVector? = null
