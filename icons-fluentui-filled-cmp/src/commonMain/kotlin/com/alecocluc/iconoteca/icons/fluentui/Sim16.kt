package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Sim16: ImageVector
    get() {
        if (_Sim16 != null) {
            return _Sim16!!
        }
        _Sim16 = ImageVector.Builder(
            name = "Sim16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 1f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 3.5f)
                verticalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 15f)
                horizontalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(5.33f)
                curveToRelative(0f, -0.66f, -0.26f, -1.3f, -0.73f, -1.77f)
                lineToRelative(-1.83f, -1.83f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8.67f, 1f)
                horizontalLineTo(5.5f)
                close()
                moveToRelative(1f, 7f)
                horizontalLineTo(8f)
                verticalLineToRelative(5f)
                horizontalLineTo(6.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 11.5f)
                verticalLineToRelative(-2f)
                curveTo(5f, 8.67f, 5.67f, 8f, 6.5f, 8f)
                close()
                moveTo(9f, 8f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(9f)
                verticalLineTo(8f)
                close()
            }
        }.build()
        return _Sim16!!
    }

@Suppress("ObjectPropertyName")
private var _Sim16: ImageVector? = null
