package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.HeartHalf: ImageVector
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
                moveTo(169.47f, 48.79f)
                arcToRelative(8f, 8f, 0f, false, false, -2.94f, -15.73f)
                curveTo(150.42f, 36.08f, 137f, 44.18f, 128f, 56f)
                curveToRelative(-11.26f, -15f, -29.36f, -24f, -50f, -24f)
                arcTo(62.07f, 62.07f, 0f, false, false, 16f, 94f)
                curveToRelative(0f, 70f, 103.79f, 126.67f, 108.21f, 129f)
                arcToRelative(7.93f, 7.93f, 0f, false, false, 7.58f, 0f)
                horizontalLineToRelative(0f)
                arcToRelative(332.57f, 332.57f, 0f, false, false, 41.09f, -27.22f)
                arcToRelative(8f, 8f, 0f, true, false, -9.76f, -12.67f)
                curveToRelative(-10.31f, 7.94f, -20f, 14.37f, -27.12f, 18.82f)
                verticalLineTo(73.7f)
                curveTo(141.84f, 60.75f, 153.94f, 51.7f, 169.47f, 48.79f)
                close()
                moveTo(120f, 202f)
                curveTo(93.58f, 185.41f, 32f, 141.71f, 32f, 94f)
                arcTo(46.06f, 46.06f, 0f, false, true, 78f, 48f)
                curveToRelative(18.91f, 0f, 34.86f, 9.78f, 42f, 25.64f)
                close()
                moveTo(232.55f, 96f)
                arcToRelative(8.85f, 8.85f, 0f, false, true, -0.89f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -7.94f, -7.12f)
                arcToRelative(45.88f, 45.88f, 0f, false, false, -20.17f, -33.14f)
                arcToRelative(8f, 8f, 0f, true, true, 8.9f, -13.29f)
                arcToRelative(61.83f, 61.83f, 0f, false, true, 27.17f, 44.67f)
                arcTo(8f, 8f, 0f, false, true, 232.55f, 96f)
                close()
                moveToRelative(-2.09f, 35.62f)
                curveToRelative(-5.67f, 11.37f, -13.94f, 23f, -24.59f, 34.49f)
                arcToRelative(8f, 8f, 0f, true, true, -11.74f, -10.86f)
                curveToRelative(9.61f, -10.4f, 17f, -20.75f, 22f, -30.77f)
                arcToRelative(8f, 8f, 0f, true, true, 14.31f, 7.14f)
                close()
            }
        }.build()
        return _HeartHalf!!
    }

@Suppress("ObjectPropertyName")
private var _HeartHalf: ImageVector? = null
