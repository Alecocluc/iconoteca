package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Shapes16: ImageVector
    get() {
        if (_Shapes16 != null) {
            return _Shapes16!!
        }
        _Shapes16 = ImageVector.Builder(
            name = "Shapes16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 2f)
                arcTo(3.5f, 3.5f, 0f, false, false, 5f, 8.96f)
                verticalLineToRelative(1.01f)
                arcTo(4.5f, 4.5f, 0f, true, true, 9.97f, 5f)
                horizontalLineToRelative(-1f)
                arcTo(3.5f, 3.5f, 0f, false, false, 5.5f, 2f)
                close()
                moveToRelative(3f, 4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6f, 8.5f)
                verticalLineToRelative(4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8.5f, 15f)
                horizontalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 6f)
                horizontalLineToRelative(-4f)
                close()
                moveTo(7f, 8.5f)
                curveTo(7f, 7.67f, 7.67f, 7f, 8.5f, 7f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-4f)
                arcTo(1.5f, 1.5f, 0f, false, true, 7f, 12.5f)
                verticalLineToRelative(-4f)
                close()
            }
        }.build()
        return _Shapes16!!
    }

@Suppress("ObjectPropertyName")
private var _Shapes16: ImageVector? = null
