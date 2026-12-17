package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Shapes20: ImageVector
    get() {
        if (_Shapes20 != null) {
            return _Shapes20!!
        }
        _Shapes20 = ImageVector.Builder(
            name = "Shapes20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 3f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -0.5f, 8.97f)
                verticalLineToRelative(1f)
                arcTo(5.5f, 5.5f, 0f, true, true, 12.98f, 7f)
                horizontalLineToRelative(-1f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 3f)
                close()
                moveToRelative(3f, 5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8f, 10.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 8f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(9f, 10.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 9f, 15.5f)
                verticalLineToRelative(-5f)
                close()
            }
        }.build()
        return _Shapes20!!
    }

@Suppress("ObjectPropertyName")
private var _Shapes20: ImageVector? = null
