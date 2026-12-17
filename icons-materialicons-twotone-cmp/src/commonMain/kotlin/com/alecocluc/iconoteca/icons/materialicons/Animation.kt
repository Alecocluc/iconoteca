package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Animation: ImageVector
    get() {
        if (_Animation != null) {
            return _Animation!!
        }
        _Animation = ImageVector.Builder(
            name = "Animation",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(5f, 12f)
                arcToRelative(5.002f, 5.002f, 0f, false, false, 7f, 7f)
                curveToRelative(-3.87f, 0f, -7f, -3.13f, -7f, -7f)
                close()
                moveToRelative(10f, -8f)
                curveToRelative(-1.13f, 0f, -2.16f, 0.37f, -3f, 1f)
                curveToRelative(3.87f, 0.01f, 7f, 3.14f, 7f, 7f)
                arcToRelative(5.002f, 5.002f, 0f, false, false, -4f, -8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 7f)
                curveToRelative(-0.6f, 0f, -1.17f, 0.11f, -1.7f, 0.3f)
                curveToRelative(-0.19f, 0.53f, -0.3f, 1.1f, -0.3f, 1.7f)
                curveToRelative(0f, 2.76f, 2.24f, 5f, 5f, 5f)
                curveToRelative(0.6f, 0f, 1.17f, -0.11f, 1.7f, -0.3f)
                curveToRelative(0.19f, -0.53f, 0.3f, -1.1f, 0.3f, -1.7f)
                curveToRelative(0f, -2.76f, -2.24f, -5f, -5f, -5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(8f, 9f)
                arcToRelative(5.002f, 5.002f, 0f, false, false, 7f, 7f)
                curveToRelative(-3.87f, -0.01f, -7f, -3.14f, -7f, -7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 2f)
                curveToRelative(-2.71f, 0f, -5.05f, 1.54f, -6.22f, 3.78f)
                arcToRelative(7.062f, 7.062f, 0f, false, false, -3f, 3f)
                arcTo(7.014f, 7.014f, 0f, false, false, 2f, 15f)
                curveToRelative(0f, 3.87f, 3.13f, 7f, 7f, 7f)
                curveToRelative(2.71f, 0f, 5.05f, -1.54f, 6.22f, -3.78f)
                arcToRelative(7.062f, 7.062f, 0f, false, false, 3f, -3f)
                arcTo(7.014f, 7.014f, 0f, false, false, 22f, 9f)
                curveToRelative(0f, -3.87f, -3.13f, -7f, -7f, -7f)
                close()
                moveTo(9f, 20f)
                arcToRelative(5.002f, 5.002f, 0f, false, true, -4f, -8f)
                curveToRelative(0f, 3.87f, 3.13f, 7f, 7f, 7f)
                curveToRelative(-0.84f, 0.63f, -1.88f, 1f, -3f, 1f)
                close()
                moveToRelative(3f, -3f)
                arcToRelative(5.002f, 5.002f, 0f, false, true, -4f, -8f)
                curveToRelative(0f, 3.86f, 3.13f, 6.99f, 7f, 7f)
                curveToRelative(-0.84f, 0.63f, -1.88f, 1f, -3f, 1f)
                close()
                moveToRelative(4.7f, -3.3f)
                curveToRelative(-0.53f, 0.19f, -1.1f, 0.3f, -1.7f, 0.3f)
                curveToRelative(-2.76f, 0f, -5f, -2.24f, -5f, -5f)
                curveToRelative(0f, -0.6f, 0.11f, -1.17f, 0.3f, -1.7f)
                curveToRelative(0.53f, -0.19f, 1.1f, -0.3f, 1.7f, -0.3f)
                curveToRelative(2.76f, 0f, 5f, 2.24f, 5f, 5f)
                curveToRelative(0f, 0.6f, -0.11f, 1.17f, -0.3f, 1.7f)
                close()
                moveTo(19f, 12f)
                curveToRelative(0f, -3.86f, -3.13f, -6.99f, -7f, -7f)
                arcToRelative(5.002f, 5.002f, 0f, false, true, 7f, 7f)
                close()
            }
        }.build()
        return _Animation!!
    }

@Suppress("ObjectPropertyName")
private var _Animation: ImageVector? = null
