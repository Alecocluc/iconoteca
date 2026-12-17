package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Headphones24: ImageVector
    get() {
        if (_Headphones24 != null) {
            return _Headphones24!!
        }
        _Headphones24 = ImageVector.Builder(
            name = "Headphones24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 12f)
                verticalLineToRelative(7f)
                arcToRelative(3f, 3f, 0f, false, true, -2.82f, 3f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.88f)
                verticalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, true, 0.88f, -1f)
                horizontalLineToRelative(4.62f)
                verticalLineToRelative(-2f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, -17f, 0f)
                verticalLineToRelative(2f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineToRelative(-7f)
                arcToRelative(10f, 10f, 0f, true, true, 20f, 0f)
                verticalLineToRelative(7f)
                verticalLineToRelative(-7f)
                close()
                moveTo(7.5f, 15.5f)
                horizontalLineToRelative(-4f)
                verticalLineTo(19f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(13f, 0f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(5f)
                horizontalLineTo(19f)
                curveToRelative(0.78f, 0f, 1.42f, -0.6f, 1.5f, -1.36f)
                verticalLineTo(15.5f)
                close()
            }
        }.build()
        return _Headphones24!!
    }

@Suppress("ObjectPropertyName")
private var _Headphones24: ImageVector? = null
