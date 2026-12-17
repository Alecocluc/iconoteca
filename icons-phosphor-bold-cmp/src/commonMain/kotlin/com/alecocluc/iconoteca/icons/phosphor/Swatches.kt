package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Swatches: ImageVector
    get() {
        if (_Swatches != null) {
            return _Swatches!!
        }
        _Swatches = ImageVector.Builder(
            name = "Swatches",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(234.79f, 149.32f)
                lineTo(215.7f, 97.11f)
                arcTo(20f, 20f, 0f, false, false, 190.12f, 85.2f)
                lineToRelative(-61.31f, 22.22f)
                lineTo(139.7f, 45.18f)
                arcTo(20f, 20f, 0f, false, false, 123.55f, 22f)
                lineTo(68.87f, 12.31f)
                arcTo(19.94f, 19.94f, 0f, false, false, 45.76f, 28.55f)
                lineToRelative(-25f, 143.13f)
                arcTo(48f, 48f, 0f, false, false, 59.4f, 227.26f)
                arcToRelative(51.19f, 51.19f, 0f, false, false, 8.7f, 0.74f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(156.19f)
                arcTo(21.74f, 21.74f, 0f, false, false, 234.79f, 149.32f)
                close()
                moveTo(91f, 184.18f)
                arcToRelative(23.84f, 23.84f, 0f, false, true, -9.86f, 15.56f)
                arcToRelative(23.28f, 23.28f, 0f, false, true, -17.56f, 3.89f)
                arcToRelative(24f, 24f, 0f, false, true, -19.23f, -27.82f)
                lineTo(68.71f, 36.66f)
                lineTo(115.37f, 45f)
                lineTo(91f, 184.18f)
                close()
                moveToRelative(23.64f, 4.13f)
                lineToRelative(9.39f, -53.64f)
                lineToRelative(70.49f, -25.54f)
                lineToRelative(16.3f, 44.59f)
                lineToRelative(-96.23f, 34.87f)
                curveTo(114.62f, 188.5f, 114.65f, 188.41f, 114.66f, 188.31f)
                close()
                moveTo(212f, 204f)
                horizontalLineTo(142.52f)
                lineTo(212f, 178.82f)
                close()
                moveTo(81.22f, 174.07f)
                lineToRelative(-1.4f, 8f)
                arcTo(12f, 12f, 0f, false, true, 68f, 192f)
                arcToRelative(12.35f, 12.35f, 0f, false, true, -2.08f, -0.18f)
                arcToRelative(12f, 12f, 0f, false, true, -9.75f, -13.89f)
                lineToRelative(1.4f, -8f)
                arcToRelative(12f, 12f, 0f, false, true, 23.64f, 4.14f)
                close()
            }
        }.build()
        return _Swatches!!
    }

@Suppress("ObjectPropertyName")
private var _Swatches: ImageVector? = null
