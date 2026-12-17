package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Sim16: ImageVector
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
                moveTo(5f, 9.5f)
                curveTo(5f, 8.67f, 5.67f, 8f, 6.5f, 8f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-3f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 11.5f)
                verticalLineToRelative(-2f)
                close()
                moveTo(6.5f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(8f)
                verticalLineTo(9f)
                horizontalLineTo(6.5f)
                close()
                moveTo(9f, 9f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(9f)
                close()
                moveTo(3f, 3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 1f)
                horizontalLineToRelative(3.17f)
                curveToRelative(0.66f, 0f, 1.3f, 0.26f, 1.77f, 0.73f)
                lineToRelative(1.83f, 1.83f)
                curveToRelative(0.47f, 0.47f, 0.73f, 1.1f, 0.73f, 1.77f)
                verticalLineToRelative(7.17f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 12.5f)
                verticalLineToRelative(-9f)
                close()
                moveTo(5.5f, 2f)
                curveTo(4.67f, 2f, 4f, 2.67f, 4f, 3.5f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(5.33f)
                curveToRelative(0f, -0.4f, -0.16f, -0.78f, -0.44f, -1.06f)
                lineTo(9.73f, 2.44f)
                arcTo(1.5f, 1.5f, 0f, false, false, 8.67f, 2f)
                horizontalLineTo(5.5f)
                close()
            }
        }.build()
        return _Sim16!!
    }

@Suppress("ObjectPropertyName")
private var _Sim16: ImageVector? = null
