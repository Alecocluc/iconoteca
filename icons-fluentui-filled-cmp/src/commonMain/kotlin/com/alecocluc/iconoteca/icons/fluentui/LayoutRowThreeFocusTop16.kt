package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutRowThreeFocusTop16: ImageVector
    get() {
        if (_LayoutRowThreeFocusTop16 != null) {
            return _LayoutRowThreeFocusTop16!!
        }
        _LayoutRowThreeFocusTop16 = ImageVector.Builder(
            name = "LayoutRowThreeFocusTop16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(13f, 9f)
                horizontalLineTo(3f)
                verticalLineTo(6f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(0f, 1f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 11.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(10f)
                close()
            }
        }.build()
        return _LayoutRowThreeFocusTop16!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutRowThreeFocusTop16: ImageVector? = null
