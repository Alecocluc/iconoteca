package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Hoodie: ImageVector
    get() {
        if (_Hoodie != null) {
            return _Hoodie!!
        }
        _Hoodie = ImageVector.Builder(
            name = "Hoodie",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(246f, 121.34f)
                lineTo(189.69f, 36.91f)
                arcTo(20f, 20f, 0f, false, false, 173.05f, 28f)
                horizontalLineTo(83f)
                arcToRelative(20f, 20f, 0f, false, false, -16.64f, 8.91f)
                lineTo(10f, 121.34f)
                arcToRelative(12f, 12f, 0f, false, false, -1.73f, 9.28f)
                lineToRelative(18.39f, 82.11f)
                curveToRelative(0f, 0.18f, 0.09f, 0.36f, 0.14f, 0.53f)
                arcTo(20f, 20f, 0f, false, false, 46.11f, 228f)
                horizontalLineTo(76f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(8f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(29.89f)
                arcToRelative(20f, 20f, 0f, false, false, 19.29f, -14.74f)
                curveToRelative(0f, -0.17f, 0.1f, -0.35f, 0.14f, -0.53f)
                lineToRelative(18.39f, -82.11f)
                arcTo(12f, 12f, 0f, false, false, 246f, 121.34f)
                close()
                moveTo(128f, 74.4f)
                lineTo(86f, 52f)
                horizontalLineToRelative(84f)
                close()
                moveTo(80f, 176f)
                verticalLineTo(76f)
                lineToRelative(16f, 8.53f)
                verticalLineTo(136f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(97.33f)
                lineToRelative(2.35f, 1.26f)
                arcToRelative(12f, 12f, 0f, false, false, 11.3f, 0f)
                lineTo(136f, 97.33f)
                verticalLineTo(128f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(84.53f)
                lineTo(176f, 76f)
                verticalLineTo(176f)
                close()
                moveTo(49.32f, 204f)
                lineTo(32.83f, 130.39f)
                lineTo(56f, 95.63f)
                verticalLineTo(180f)
                arcToRelative(20f, 20f, 0f, false, false, 16f, 19.6f)
                verticalLineTo(204f)
                close()
                moveToRelative(157.36f, 0f)
                horizontalLineTo(184f)
                verticalLineToRelative(-4.4f)
                arcTo(20f, 20f, 0f, false, false, 200f, 180f)
                verticalLineTo(95.63f)
                lineToRelative(23.17f, 34.76f)
                close()
            }
        }.build()
        return _Hoodie!!
    }

@Suppress("ObjectPropertyName")
private var _Hoodie: ImageVector? = null
