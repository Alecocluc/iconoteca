package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutRowThree16: ImageVector
    get() {
        if (_LayoutRowThree16 != null) {
            return _LayoutRowThree16!!
        }
        _LayoutRowThree16 = ImageVector.Builder(
            name = "LayoutRowThree16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 5f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(12f)
                close()
                moveTo(2f, 6f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(12f)
                verticalLineTo(6f)
                horizontalLineTo(2f)
                close()
                moveToRelative(0f, 5.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                close()
            }
        }.build()
        return _LayoutRowThree16!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutRowThree16: ImageVector? = null
