package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Vip16: ImageVector
    get() {
        if (_Vip16 != null) {
            return _Vip16!!
        }
        _Vip16 = ImageVector.Builder(
            name = "Vip16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 5.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 10.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 3f)
                horizontalLineToRelative(9f)
                close()
                moveTo(6.97f, 5.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.67f, 0.23f)
                lineTo(5f, 8.63f)
                lineToRelative(-1.3f, -2.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.9f, 0.44f)
                lineToRelative(1.75f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.9f, 0f)
                lineToRelative(1.75f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.23f, -0.67f)
                close()
                moveToRelative(1.53f, -0.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(2f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(9f)
                horizontalLineToRelative(0.63f)
                arcToRelative(1.62f, 1.62f, 0f, true, false, 0f, -3.25f)
                horizontalLineTo(10.5f)
                close()
                moveToRelative(1.13f, 1f)
                arcToRelative(0.62f, 0.62f, 0f, true, true, 0f, 1.25f)
                horizontalLineTo(11f)
                verticalLineTo(6.75f)
                horizontalLineToRelative(0.63f)
                close()
            }
        }.build()
        return _Vip16!!
    }

@Suppress("ObjectPropertyName")
private var _Vip16: ImageVector? = null
