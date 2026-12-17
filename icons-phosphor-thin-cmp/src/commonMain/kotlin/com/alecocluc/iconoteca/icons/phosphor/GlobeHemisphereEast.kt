package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GlobeHemisphereEast: ImageVector
    get() {
        if (_GlobeHemisphereEast != null) {
            return _GlobeHemisphereEast!!
        }
        _GlobeHemisphereEast = ImageVector.Builder(
            name = "GlobeHemisphereEast",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(0f, 8f)
                arcToRelative(91.48f, 91.48f, 0f, false, true, 52f, 16.15f)
                verticalLineTo(74f)
                arcToRelative(4f, 4f, 0f, false, true, -1f, 2.61f)
                lineToRelative(-22.17f, 25.76f)
                arcToRelative(4f, 4f, 0f, false, true, -2.49f, 1.35f)
                lineTo(122.9f, 108f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, -2.88f, -0.72f)
                lineToRelative(-0.16f, -0.11f)
                lineTo(100.13f, 94.22f)
                arcTo(12f, 12f, 0f, false, false, 83.2f, 97.33f)
                lineToRelative(-21f, 31.3f)
                arcToRelative(11.93f, 11.93f, 0f, false, false, -2f, 6.6f)
                lineTo(60f, 171.46f)
                arcToRelative(4f, 4f, 0f, false, true, -1.8f, 3.33f)
                lineToRelative(-6.65f, 4.36f)
                arcTo(92f, 92f, 0f, false, true, 128f, 36f)
                close()
                moveTo(56.32f, 185.6f)
                lineToRelative(6.29f, -4.13f)
                arcToRelative(12f, 12f, 0f, false, false, 5.41f, -10f)
                lineToRelative(0.21f, -36.23f)
                arcToRelative(4f, 4f, 0f, false, true, 0.67f, -2.2f)
                lineToRelative(20.95f, -31.3f)
                arcToRelative(4f, 4f, 0f, false, true, 5.67f, -1f)
                lineToRelative(0.15f, 0.11f)
                lineToRelative(19.74f, 12.91f)
                arcToRelative(12f, 12f, 0f, false, false, 8.56f, 2.11f)
                lineToRelative(31.47f, -4.26f)
                arcToRelative(12f, 12f, 0f, false, false, 7.49f, -4.06f)
                lineTo(185.1f, 81.81f)
                arcTo(12f, 12f, 0f, false, false, 188f, 74f)
                verticalLineTo(58.31f)
                arcTo(91.91f, 91.91f, 0f, false, true, 213.5f, 162f)
                lineToRelative(-20.57f, -18.82f)
                arcToRelative(12f, 12f, 0f, false, false, -12.7f, -2.22f)
                lineToRelative(-30.45f, 12.66f)
                arcToRelative(12.06f, 12.06f, 0f, false, false, -7.27f, 9.33f)
                lineToRelative(-2.38f, 16.19f)
                arcTo(12f, 12f, 0f, false, false, 149f, 192.46f)
                lineToRelative(21.45f, 5.63f)
                arcToRelative(4f, 4f, 0f, false, true, 1.82f, 1f)
                lineToRelative(5.94f, 6f)
                arcTo(91.85f, 91.85f, 0f, false, true, 56.32f, 185.6f)
                close()
                moveToRelative(128.43f, 14.76f)
                lineToRelative(-6.86f, -6.88f)
                arcToRelative(12f, 12f, 0f, false, false, -5.45f, -3.13f)
                lineTo(151f, 184.72f)
                arcToRelative(4f, 4f, 0f, false, true, -3f, -4.45f)
                lineToRelative(2.39f, -16.2f)
                arcToRelative(4f, 4f, 0f, false, true, 2.42f, -3.11f)
                lineToRelative(30.45f, -12.65f)
                arcToRelative(4f, 4f, 0f, false, true, 4.24f, 0.74f)
                lineTo(210f, 169.62f)
                arcTo(92.43f, 92.43f, 0f, false, true, 184.75f, 200.36f)
                close()
            }
        }.build()
        return _GlobeHemisphereEast!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeHemisphereEast: ImageVector? = null
