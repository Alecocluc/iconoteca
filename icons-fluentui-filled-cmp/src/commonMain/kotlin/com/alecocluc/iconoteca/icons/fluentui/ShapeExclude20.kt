package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShapeExclude20: ImageVector
    get() {
        if (_ShapeExclude20 != null) {
            return _ShapeExclude20!!
        }
        _ShapeExclude20 = ImageVector.Builder(
            name = "ShapeExclude20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 10.5f)
                verticalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 13f, 4.5f)
                verticalLineTo(7f)
                horizontalLineTo(9.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7f, 9.5f)
                verticalLineTo(13f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 10.5f)
                close()
                moveTo(7f, 13f)
                verticalLineToRelative(2.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9.5f, 18f)
                horizontalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 7f)
                horizontalLineTo(13f)
                verticalLineToRelative(3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _ShapeExclude20!!
    }

@Suppress("ObjectPropertyName")
private var _ShapeExclude20: ImageVector? = null
