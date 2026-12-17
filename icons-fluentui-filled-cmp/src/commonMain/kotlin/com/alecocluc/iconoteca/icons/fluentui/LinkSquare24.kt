package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LinkSquare24: ImageVector
    get() {
        if (_LinkSquare24 != null) {
            return _LinkSquare24!!
        }
        _LinkSquare24 = ImageVector.Builder(
            name = "LinkSquare24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 3f)
                arcTo(3.5f, 3.5f, 0f, false, false, 3f, 6.5f)
                verticalLineToRelative(6f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6.5f, 16f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-0.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 12.5f)
                verticalLineToRelative(-6f)
                curveTo(5f, 5.67f, 5.67f, 5f, 6.5f, 5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(11f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-6f)
                arcTo(3.5f, 3.5f, 0f, false, false, 12.5f, 3f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(3.5f, 8.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineTo(13f)
                verticalLineTo(8f)
                horizontalLineToRelative(-1.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 8f, 11.5f)
                verticalLineToRelative(6f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, 3.5f)
                horizontalLineToRelative(6f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-6f)
                arcTo(3.5f, 3.5f, 0f, false, false, 17.5f, 8f)
                horizontalLineTo(17f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-6f)
                close()
            }
        }.build()
        return _LinkSquare24!!
    }

@Suppress("ObjectPropertyName")
private var _LinkSquare24: ImageVector? = null
