package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataBarVertical16: ImageVector
    get() {
        if (_DataBarVertical16 != null) {
            return _DataBarVertical16!!
        }
        _DataBarVertical16 = ImageVector.Builder(
            name = "DataBarVertical16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 2f)
                curveTo(2.67f, 2f, 2f, 2.67f, 2f, 3.5f)
                verticalLineToRelative(9f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-9f)
                curveTo(5f, 2.67f, 4.33f, 2f, 3.5f, 2f)
                close()
                moveToRelative(4f, 3f)
                curveTo(6.67f, 5f, 6f, 5.67f, 6f, 6.5f)
                verticalLineToRelative(6f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-6f)
                curveTo(9f, 5.67f, 8.33f, 5f, 7.5f, 5f)
                close()
                moveToRelative(4f, 3f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
            }
        }.build()
        return _DataBarVertical16!!
    }

@Suppress("ObjectPropertyName")
private var _DataBarVertical16: ImageVector? = null
