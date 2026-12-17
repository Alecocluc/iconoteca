package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Filled.World: ImageVector
    get() {
        if (_World != null) {
            return _World!!
        }
        _World = ImageVector.Builder(
            name = "World",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.165f, 16f)
                arcToRelative(10f, 10f, 0f, false, true, -8.434f, 5.973f)
                arcToRelative(1f, 1f, 0f, false, false, 0.617f, -0.444f)
                arcToRelative(18f, 18f, 0f, false, false, 2.28f, -5.528f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.372f, 16f)
                arcToRelative(18f, 18f, 0f, false, false, 2.28f, 5.53f)
                arcToRelative(1f, 1f, 0f, false, false, 0.616f, 0.443f)
                arcToRelative(10f, 10f, 0f, false, true, -8.433f, -5.973f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.57f, 16f)
                arcToRelative(16f, 16f, 0f, false, true, -1.57f, 3.884f)
                arcToRelative(16f, 16f, 0f, false, true, -1.57f, -3.884f)
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.034f, 10f)
                arcToRelative(18f, 18f, 0f, false, false, 0f, 4f)
                horizontalLineToRelative(-5.832f)
                arcToRelative(10f, 10f, 0f, false, true, -0.002f, -4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.952f, 10f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, 4f)
                horizontalLineToRelative(-3.904f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, -4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.8f, 10f)
                arcToRelative(10.05f, 10.05f, 0f, false, true, -0.002f, 4f)
                horizontalLineToRelative(-5.832f)
                curveToRelative(0.149f, -1.329f, 0.149f, -2.67f, 0f, -4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.267f, 2.027f)
                arcToRelative(1f, 1f, 0f, false, false, -0.615f, 0.444f)
                arcToRelative(18f, 18f, 0f, false, false, -2.28f, 5.529f)
                horizontalLineToRelative(-5.54f)
                arcToRelative(10.01f, 10.01f, 0f, false, true, 8.334f, -5.967f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 4.116f)
                arcToRelative(16f, 16f, 0f, false, true, 1.57f, 3.885f)
                horizontalLineToRelative(-3.14f)
                curveToRelative(0.34f, -1.317f, 0.85f, -2.6f, 1.53f, -3.817f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.733f, 2.026f)
                arcToRelative(10.01f, 10.01f, 0f, false, true, 8.435f, 5.974f)
                horizontalLineToRelative(-5.54f)
                arcToRelative(18f, 18f, 0f, false, false, -2.28f, -5.53f)
                arcToRelative(1f, 1f, 0f, false, false, -0.517f, -0.414f)
                close()
            }
        }.build()
        return _World!!
    }

@Suppress("ObjectPropertyName")
private var _World: ImageVector? = null
