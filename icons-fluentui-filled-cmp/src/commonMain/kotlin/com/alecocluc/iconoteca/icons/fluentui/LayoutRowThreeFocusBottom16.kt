package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutRowThreeFocusBottom16: ImageVector
    get() {
        if (_LayoutRowThreeFocusBottom16 != null) {
            return _LayoutRowThreeFocusBottom16!!
        }
        _LayoutRowThreeFocusBottom16 = ImageVector.Builder(
            name = "LayoutRowThreeFocusBottom16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 14f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(13f, 7f)
                horizontalLineTo(3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(10f)
                verticalLineTo(7f)
                close()
                moveToRelative(0f, -1f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(10f)
                close()
            }
        }.build()
        return _LayoutRowThreeFocusBottom16!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutRowThreeFocusBottom16: ImageVector? = null
