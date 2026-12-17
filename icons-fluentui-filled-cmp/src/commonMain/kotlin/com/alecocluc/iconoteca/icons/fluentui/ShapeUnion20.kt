package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShapeUnion20: ImageVector
    get() {
        if (_ShapeUnion20 != null) {
            return _ShapeUnion20!!
        }
        _ShapeUnion20 = ImageVector.Builder(
            name = "ShapeUnion20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 13f)
                horizontalLineTo(7f)
                verticalLineToRelative(2.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9.5f, 18f)
                horizontalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 7f)
                horizontalLineTo(13f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10.5f, 2f)
                horizontalLineToRelative(-6f)
                close()
            }
        }.build()
        return _ShapeUnion20!!
    }

@Suppress("ObjectPropertyName")
private var _ShapeUnion20: ImageVector? = null
