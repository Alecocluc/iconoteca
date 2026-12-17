package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Headphones16: ImageVector
    get() {
        if (_Headphones16 != null) {
            return _Headphones16!!
        }
        _Headphones16 = ImageVector.Builder(
            name = "Headphones16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, false, true, 7f, 7f)
                verticalLineToRelative(4.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(14f)
                verticalLineTo(8f)
                arcTo(6f, 6f, 0f, false, false, 2f, 8f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.49f, -2.24f)
                lineTo(1f, 12.5f)
                verticalLineTo(8f)
                arcToRelative(7f, 7f, 0f, false, true, 7f, -7f)
                close()
                moveTo(2f, 12.5f)
                verticalLineToRelative(0.15f)
                arcTo(1.5f, 1.5f, 0f, false, false, 3.5f, 14f)
                horizontalLineTo(5f)
                verticalLineToRelative(-4f)
                horizontalLineTo(2f)
                verticalLineToRelative(2.5f)
                close()
                moveToRelative(9f, 1.5f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(4f)
                close()
            }
        }.build()
        return _Headphones16!!
    }

@Suppress("ObjectPropertyName")
private var _Headphones16: ImageVector? = null
