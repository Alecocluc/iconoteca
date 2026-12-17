package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.HeartHalf: ImageVector
    get() {
        if (_HeartHalf != null) {
            return _HeartHalf!!
        }
        _HeartHalf = ImageVector.Builder(
            name = "HeartHalf",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(169.1f, 46.82f)
                arcTo(6f, 6f, 0f, true, false, 166.9f, 35f)
                curveTo(150.3f, 38.13f, 136.65f, 46.82f, 128f, 59.4f)
                curveTo(117.3f, 43.5f, 99f, 34f, 78f, 34f)
                arcTo(60.07f, 60.07f, 0f, false, false, 18f, 94f)
                curveToRelative(0f, 29.2f, 18.2f, 59.59f, 54.1f, 90.31f)
                arcToRelative(334.68f, 334.68f, 0f, false, false, 53.06f, 37f)
                arcToRelative(5.93f, 5.93f, 0f, false, false, 5.68f, 0f)
                horizontalLineToRelative(0f)
                arcToRelative(329.42f, 329.42f, 0f, false, false, 40.82f, -27f)
                arcToRelative(6f, 6f, 0f, false, false, -7.32f, -9.51f)
                arcTo(341.88f, 341.88f, 0f, false, true, 134f, 205.56f)
                verticalLineTo(73.28f)
                curveTo(140f, 59.5f, 152.76f, 49.88f, 169.1f, 46.82f)
                close()
                moveTo(122f, 205.54f)
                curveTo(97.4f, 190.51f, 30f, 144.7f, 30f, 94f)
                arcTo(48.05f, 48.05f, 0f, false, true, 78f, 46f)
                curveToRelative(19.87f, 0f, 36.62f, 10.4f, 44f, 27.22f)
                close()
                moveTo(232.33f, 94f)
                arcToRelative(5f, 5f, 0f, false, true, -0.67f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, -5.95f, -5.34f)
                arcToRelative(47.89f, 47.89f, 0f, false, false, -21.05f, -34.58f)
                arcToRelative(6f, 6f, 0f, true, true, 6.68f, -10f)
                arcToRelative(59.85f, 59.85f, 0f, false, true, 26.29f, 43.23f)
                arcTo(6f, 6f, 0f, false, true, 232.33f, 94f)
                close()
                moveToRelative(-3.66f, 36.72f)
                curveToRelative(-5.58f, 11.2f, -13.75f, 22.65f, -24.26f, 34f)
                arcToRelative(6f, 6f, 0f, false, true, -8.82f, -8.15f)
                curveToRelative(9.75f, -10.54f, 17.27f, -21.05f, 22.35f, -31.24f)
                arcToRelative(6f, 6f, 0f, true, true, 10.73f, 5.36f)
                close()
            }
        }.build()
        return _HeartHalf!!
    }

@Suppress("ObjectPropertyName")
private var _HeartHalf: ImageVector? = null
