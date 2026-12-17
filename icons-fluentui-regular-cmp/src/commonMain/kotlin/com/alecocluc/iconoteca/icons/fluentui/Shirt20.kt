package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Shirt20: ImageVector
    get() {
        if (_Shirt20 != null) {
            return _Shirt20!!
        }
        _Shirt20 = ImageVector.Builder(
            name = "Shirt20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.27f, 3.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.42f, -0.01f)
                lineToRelative(4.62f, 1.85f)
                arcToRelative(1f, 1f, 0f, false, true, 0.62f, 1.09f)
                lineToRelative(-0.37f, 2.18f)
                arcToRelative(1f, 1f, 0f, false, true, -0.98f, 0.84f)
                horizontalLineTo(15f)
                verticalLineToRelative(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(9f)
                horizontalLineTo(3.42f)
                arcToRelative(1f, 1f, 0f, false, true, -0.98f, -0.84f)
                lineToRelative(-0.37f, -2.18f)
                arcToRelative(1f, 1f, 0f, false, true, 0.62f, -1.1f)
                lineTo(7.3f, 3.05f)
                lineToRelative(0.1f, -0.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.58f, 0.37f)
                curveTo(8.13f, 3.95f, 8.74f, 5f, 10f, 5f)
                curveToRelative(1.26f, 0f, 1.87f, -1.05f, 2.01f, -1.62f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.26f, -0.33f)
                close()
                moveToRelative(0.52f, 1.1f)
                arcTo(3.04f, 3.04f, 0f, false, true, 10f, 6f)
                arcToRelative(3.04f, 3.04f, 0f, false, true, -2.8f, -1.85f)
                lineTo(3.07f, 5.81f)
                lineTo(3.42f, 8f)
                horizontalLineTo(5.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(16f)
                horizontalLineToRelative(8f)
                verticalLineTo(8.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2.08f)
                lineToRelative(0.36f, -2.19f)
                lineToRelative(-4.15f, -1.66f)
                close()
            }
        }.build()
        return _Shirt20!!
    }

@Suppress("ObjectPropertyName")
private var _Shirt20: ImageVector? = null
