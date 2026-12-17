package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AnimalDog16: ImageVector
    get() {
        if (_AnimalDog16 != null) {
            return _AnimalDog16!!
        }
        _AnimalDog16 = ImageVector.Builder(
            name = "AnimalDog16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 14f)
                curveToRelative(0.31f, 0f, 0.56f, -0.15f, 0.73f, -0.37f)
                curveToRelative(0.2f, -0.24f, 0.27f, -0.51f, 0.27f, -0.63f)
                curveToRelative(0f, -0.7f, 0.03f, -1.5f, 0.19f, -2.25f)
                curveToRelative(0.15f, -0.75f, 0.42f, -1.5f, 0.94f, -2.08f)
                curveToRelative(0.45f, -0.51f, 0.91f, -1.1f, 1.27f, -1.9f)
                curveToRelative(0.22f, -0.5f, 0.4f, -1.13f, 0.51f, -1.89f)
                arcTo(1.5f, 1.5f, 0f, false, false, 10f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-1f)
                curveTo(8f, 1.67f, 8.67f, 1f, 9.5f, 1f)
                horizontalLineToRelative(1.22f)
                curveToRelative(0.27f, 0f, 0.54f, 0.07f, 0.77f, 0.21f)
                lineToRelative(1.78f, 1.07f)
                curveToRelative(0.45f, 0.27f, 0.73f, 0.76f, 0.73f, 1.29f)
                verticalLineToRelative(0.93f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(6.05f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2f, 2.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(11f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.82f, -0.4f, -1.54f, -1f, -2f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(1.55f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.5f, -0.05f)
                horizontalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1.49f, 1.49f, 0f, false, true, 1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                horizontalLineTo(3.75f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -1.53f, -5.04f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.56f, 0.83f)
                arcTo(1.75f, 1.75f, 0f, false, false, 3.75f, 14f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _AnimalDog16!!
    }

@Suppress("ObjectPropertyName")
private var _AnimalDog16: ImageVector? = null
