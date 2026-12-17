package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TabGroup20: ImageVector
    get() {
        if (_TabGroup20 != null) {
            return _TabGroup20!!
        }
        _TabGroup20 = ImageVector.Builder(
            name = "TabGroup20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 6.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 14f)
                horizontalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 4f)
                horizontalLineToRelative(-11f)
                close()
                moveTo(5f, 9f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-7f)
                arcTo(0.5f, 0.5f, 0f, false, true, 5f, 9f)
                close()
                moveToRelative(-1.5f, 6f)
                curveToRelative(0.46f, 0.6f, 1.19f, 1f, 2f, 1f)
                horizontalLineToRelative(9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.82f, -0.39f, -1.54f, -1f, -2f)
                verticalLineToRelative(5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-11f)
                close()
            }
        }.build()
        return _TabGroup20!!
    }

@Suppress("ObjectPropertyName")
private var _TabGroup20: ImageVector? = null
