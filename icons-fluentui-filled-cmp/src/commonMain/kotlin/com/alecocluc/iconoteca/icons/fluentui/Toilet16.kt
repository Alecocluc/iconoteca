package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Toilet16: ImageVector
    get() {
        if (_Toilet16 != null) {
            return _Toilet16!!
        }
        _Toilet16 = ImageVector.Builder(
            name = "Toilet16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 10.96f)
                curveToRelative(0.17f, 0.03f, 0.33f, 0.04f, 0.5f, 0.04f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -0.91f, -1.41f)
                lineToRelative(0.69f, -1.53f)
                arcToRelative(5.97f, 5.97f, 0f, false, false, 7.72f, -1.1f)
                close()
                moveTo(3.5f, 9f)
                horizontalLineToRelative(6.67f)
                arcToRelative(3f, 3f, 0f, false, false, 1.31f, 1.58f)
                arcTo(4.98f, 4.98f, 0f, false, true, 3.41f, 9f)
                horizontalLineToRelative(0.1f)
                close()
                moveToRelative(10f, -8f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineTo(2.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(1f)
                close()
                moveTo(10f, 8f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _Toilet16!!
    }

@Suppress("ObjectPropertyName")
private var _Toilet16: ImageVector? = null
