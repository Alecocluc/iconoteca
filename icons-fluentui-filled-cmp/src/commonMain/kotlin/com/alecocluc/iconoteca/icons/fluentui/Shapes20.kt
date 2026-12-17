package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Shapes20: ImageVector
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
                moveTo(2f, 7.5f)
                arcTo(5.5f, 5.5f, 0f, false, true, 12.98f, 7f)
                horizontalLineTo(10.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 7f, 10.5f)
                verticalLineToRelative(2.48f)
                arcTo(5.5f, 5.5f, 0f, false, true, 2f, 7.5f)
                close()
                moveToRelative(8.5f, 0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8f, 10.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 8f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _Shapes20!!
    }

@Suppress("ObjectPropertyName")
private var _Shapes20: ImageVector? = null
