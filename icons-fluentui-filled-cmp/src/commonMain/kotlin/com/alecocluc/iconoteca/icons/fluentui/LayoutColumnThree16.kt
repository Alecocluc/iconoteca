package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutColumnThree16: ImageVector
    get() {
        if (_LayoutColumnThree16 != null) {
            return _LayoutColumnThree16!!
        }
        _LayoutColumnThree16 = ImageVector.Builder(
            name = "LayoutColumnThree16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 14f)
                horizontalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineTo(11f)
                verticalLineToRelative(12f)
                close()
                moveTo(10f, 2f)
                horizontalLineTo(6f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(4f)
                verticalLineTo(2f)
                close()
                moveTo(4.5f, 2f)
                horizontalLineTo(5f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                close()
            }
        }.build()
        return _LayoutColumnThree16!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnThree16: ImageVector? = null
