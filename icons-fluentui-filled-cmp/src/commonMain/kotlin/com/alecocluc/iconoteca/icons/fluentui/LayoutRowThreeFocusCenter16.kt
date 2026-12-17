package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutRowThreeFocusCenter16: ImageVector
    get() {
        if (_LayoutRowThreeFocusCenter16 != null) {
            return _LayoutRowThreeFocusCenter16!!
        }
        _LayoutRowThreeFocusCenter16 = ImageVector.Builder(
            name = "LayoutRowThreeFocusCenter16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 11.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(7f)
                close()
                moveTo(4.5f, 13f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 11.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(13f, 6f)
                horizontalLineTo(3f)
                verticalLineTo(4.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _LayoutRowThreeFocusCenter16!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutRowThreeFocusCenter16: ImageVector? = null
