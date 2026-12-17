package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.HandsClapping: ImageVector
    get() {
        if (_HandsClapping != null) {
            return _HandsClapping!!
        }
        _HandsClapping = ImageVector.Builder(
            name = "HandsClapping",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168f, 24f)
                verticalLineTo(8f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(35.83f, 17f)
                arcToRelative(8f, 8f, 0f, false, false, 11f, -2.66f)
                lineToRelative(8f, -13.11f)
                arcToRelative(8f, 8f, 0f, true, false, -13.66f, -8.33f)
                lineToRelative(-8f, 13.1f)
                arcTo(8f, 8f, 0f, false, false, 203.82f, 41f)
                close()
                moveToRelative(47.44f, 12.59f)
                arcToRelative(8f, 8f, 0f, false, false, -10.06f, -5.16f)
                lineToRelative(-15f, 4.85f)
                arcToRelative(8f, 8f, 0f, false, false, 2.45f, 15.62f)
                arcToRelative(8.1f, 8.1f, 0f, false, false, 2.46f, -0.39f)
                lineToRelative(15f, -4.85f)
                arcTo(8f, 8f, 0f, false, false, 251.26f, 53.55f)
                close()
                moveToRelative(-30f, 39.94f)
                arcTo(79.71f, 79.71f, 0f, false, true, 208.67f, 190f)
                arcTo(80f, 80f, 0f, false, true, 62.48f, 208f)
                lineToRelative(-35f, -60.63f)
                arcTo(26f, 26f, 0f, false, true, 46.66f, 108.6f)
                lineToRelative(-4f, -6.94f)
                arcTo(26f, 26f, 0f, false, true, 61f, 63f)
                arcTo(26f, 26f, 0f, false, true, 72.39f, 31.63f)
                arcToRelative(26f, 26f, 0f, false, true, 30.81f, 3.58f)
                arcTo(26f, 26f, 0f, false, true, 147.08f, 37f)
                lineToRelative(12f, 20.79f)
                arcToRelative(26f, 26f, 0f, false, true, 43.17f, 2.78f)
                close()
                moveToRelative(-27.68f, 91.08f)
                arcTo(63.65f, 63.65f, 0f, false, false, 187.19f, 136f)
                lineToRelative(-19f, -32.91f)
                arcToRelative(10f, 10f, 0f, false, false, -17.75f, 9.18f)
                lineTo(161.86f, 132f)
                arcTo(8f, 8f, 0f, true, true, 148f, 140f)
                lineTo(113f, 79.53f)
                arcTo(10f, 10f, 0f, false, false, 95.63f, 89.4f)
                lineTo(120.25f, 132f)
                arcToRelative(8f, 8f, 0f, true, true, -13.85f, 8f)
                lineTo(73.83f, 83.66f)
                arcToRelative(10f, 10f, 0f, true, false, -17.32f, 10f)
                lineToRelative(16f, 27.72f)
                lineToRelative(20f, 34.64f)
                arcToRelative(8f, 8f, 0f, true, true, -13.86f, 8f)
                lineToRelative(-20f, -34.64f)
                arcToRelative(10f, 10f, 0f, false, false, -17.32f, 10f)
                lineToRelative(35f, 60.63f)
                arcToRelative(64f, 64f, 0f, false, false, 117.25f, -15.44f)
                close()
            }
        }.build()
        return _HandsClapping!!
    }

@Suppress("ObjectPropertyName")
private var _HandsClapping: ImageVector? = null
