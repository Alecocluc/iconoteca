package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Toilet16: ImageVector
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
                moveTo(13.5f, 1f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, 2.45f)
                verticalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -0.91f, -1.41f)
                lineToRelative(1.1f, -2.45f)
                arcToRelative(5f, 5f, 0f, false, true, -2.1f, -3.2f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3.5f, 5f)
                horizontalLineTo(10f)
                verticalLineTo(2.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(2f)
                close()
                moveTo(12f, 10f)
                arcToRelative(4.99f, 4.99f, 0f, false, true, -5.93f, 1.61f)
                lineTo(5f, 14f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-3f)
                close()
                moveTo(4.13f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 6.95f, 1.55f)
                arcTo(2.5f, 2.5f, 0f, false, true, 10.05f, 8f)
                horizontalLineTo(4.13f)
                close()
                moveToRelative(7.37f, -6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(-8f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(10f)
                verticalLineTo(6f)
                horizontalLineTo(3.5f)
                close()
            }
        }.build()
        return _Toilet16!!
    }

@Suppress("ObjectPropertyName")
private var _Toilet16: ImageVector? = null
