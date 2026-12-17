package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Broom: ImageVector
    get() {
        if (_Broom != null) {
            return _Broom!!
        }
        _Broom = ImageVector.Builder(
            name = "Broom",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(237.24f, 213.21f)
                curveTo(216.12f, 203f, 204f, 180.64f, 204f, 152f)
                verticalLineTo(134.73f)
                arcToRelative(19.94f, 19.94f, 0f, false, false, -12.62f, -18.59f)
                lineToRelative(-24.86f, -9.81f)
                arcToRelative(4f, 4f, 0f, false, true, -2.26f, -5.14f)
                lineToRelative(21.33f, -53f)
                arcTo(32f, 32f, 0f, false, false, 167.17f, 6f)
                arcTo(32.13f, 32.13f, 0f, false, false, 126.25f, 24.2f)
                lineToRelative(-0.07f, 0.18f)
                lineToRelative(-21f, 53.09f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, -2.14f, 2.2f)
                arcToRelative(3.89f, 3.89f, 0f, false, true, -3f, 0.06f)
                lineTo(74.6f, 69.43f)
                arcTo(19.89f, 19.89f, 0f, false, false, 52.87f, 74f)
                curveTo(31.06f, 96.43f, 20f, 122.68f, 20f, 152f)
                arcToRelative(115.46f, 115.46f, 0f, false, false, 32.29f, 80.3f)
                arcTo(12f, 12f, 0f, false, false, 61f, 236f)
                horizontalLineTo(232f)
                arcToRelative(12f, 12f, 0f, false, false, 5.24f, -22.79f)
                close()
                moveTo(68.19f, 92.73f)
                lineTo(91.06f, 102f)
                arcTo(28f, 28f, 0f, false, false, 127.5f, 86.31f)
                lineToRelative(20.95f, -53f)
                arcToRelative(8.32f, 8.32f, 0f, false, true, 10.33f, -4.81f)
                arcToRelative(8f, 8f, 0f, false, true, 4.61f, 10.57f)
                arcToRelative(1.17f, 1.17f, 0f, false, false, 0f, 0.11f)
                lineTo(142f, 92.29f)
                arcToRelative(28.05f, 28.05f, 0f, false, false, 15.68f, 36.33f)
                lineTo(180f, 137.45f)
                verticalLineTo(152f)
                curveToRelative(0f, 1f, 0f, 2.07f, 0.05f, 3.1f)
                lineToRelative(-122.44f, -49f)
                arcTo(101.91f, 101.91f, 0f, false, true, 68.19f, 92.73f)
                close()
                moveTo(116.74f, 212f)
                arcToRelative(83.73f, 83.73f, 0f, false, true, -22.09f, -39f)
                arcToRelative(12f, 12f, 0f, false, false, -23.25f, 6f)
                arcToRelative(110.27f, 110.27f, 0f, false, false, 14.49f, 33f)
                horizontalLineTo(66.25f)
                arcTo(91.53f, 91.53f, 0f, false, true, 44f, 152f)
                arcToRelative(84f, 84f, 0f, false, true, 3.41f, -24.11f)
                lineToRelative(136.67f, 54.66f)
                arcTo(86.58f, 86.58f, 0f, false, false, 198.66f, 212f)
                close()
            }
        }.build()
        return _Broom!!
    }

@Suppress("ObjectPropertyName")
private var _Broom: ImageVector? = null
