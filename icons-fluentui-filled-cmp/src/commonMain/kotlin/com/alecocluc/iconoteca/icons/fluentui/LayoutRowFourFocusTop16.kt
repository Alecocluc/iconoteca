package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutRowFourFocusTop16: ImageVector
    get() {
        if (_LayoutRowFourFocusTop16 != null) {
            return _LayoutRowFourFocusTop16!!
        }
        _LayoutRowFourFocusTop16 = ImageVector.Builder(
            name = "LayoutRowFourFocusTop16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7f)
                close()
                moveTo(3f, 5f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(2f)
                horizontalLineTo(3f)
                verticalLineTo(5f)
                close()
                moveToRelative(0f, 3f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(2f)
                horizontalLineTo(3f)
                verticalLineTo(8f)
                close()
                moveToRelative(0f, 3f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 11.5f)
                verticalLineTo(11f)
                close()
            }
        }.build()
        return _LayoutRowFourFocusTop16!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutRowFourFocusTop16: ImageVector? = null
