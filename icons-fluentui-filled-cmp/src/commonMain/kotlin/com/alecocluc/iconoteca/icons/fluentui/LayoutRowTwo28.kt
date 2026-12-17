package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutRowTwo28: ImageVector
    get() {
        if (_LayoutRowTwo28 != null) {
            return _LayoutRowTwo28!!
        }
        _LayoutRowTwo28 = ImageVector.Builder(
            name = "LayoutRowTwo28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 3f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 6.75f)
                verticalLineToRelative(6.5f)
                horizontalLineToRelative(22f)
                verticalLineToRelative(-6.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21.25f, 3f)
                horizontalLineTo(6.75f)
                close()
                moveTo(25f, 14.75f)
                horizontalLineTo(3f)
                verticalLineToRelative(6.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.75f, 25f)
                horizontalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 25f, 21.25f)
                verticalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _LayoutRowTwo28!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutRowTwo28: ImageVector? = null
