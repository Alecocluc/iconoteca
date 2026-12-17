package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataBarVerticalAscending16: ImageVector
    get() {
        if (_DataBarVerticalAscending16 != null) {
            return _DataBarVerticalAscending16!!
        }
        _DataBarVerticalAscending16 = ImageVector.Builder(
            name = "DataBarVerticalAscending16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 2f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(9f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                close()
                moveToRelative(-4f, 3f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineToRelative(-6f)
                curveTo(7f, 5.67f, 7.67f, 5f, 8.5f, 5f)
                close()
                moveToRelative(-4f, 3f)
                curveTo(5.33f, 8f, 6f, 8.67f, 6f, 9.5f)
                verticalLineToRelative(3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineToRelative(-3f)
                curveTo(3f, 8.67f, 3.67f, 8f, 4.5f, 8f)
                close()
            }
        }.build()
        return _DataBarVerticalAscending16!!
    }

@Suppress("ObjectPropertyName")
private var _DataBarVerticalAscending16: ImageVector? = null
