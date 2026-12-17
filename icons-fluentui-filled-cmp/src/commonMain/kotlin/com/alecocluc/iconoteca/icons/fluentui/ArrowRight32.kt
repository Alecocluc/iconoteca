package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowRight32: ImageVector
    get() {
        if (_ArrowRight32 != null) {
            return _ArrowRight32!!
        }
        _ArrowRight32 = ImageVector.Builder(
            name = "ArrowRight32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 16f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(20.54f)
                lineToRelative(-7.44f, -7.63f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 1.8f, -1.74f)
                lineToRelative(9.5f, 9.74f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 1.76f)
                lineToRelative(-9.5f, 9.74f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.8f, -1.74f)
                lineToRelative(7.44f, -7.63f)
                horizontalLineTo(4.25f)
                curveTo(3.56f, 17.25f, 3f, 16.69f, 3f, 16f)
                close()
            }
        }.build()
        return _ArrowRight32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRight32: ImageVector? = null
