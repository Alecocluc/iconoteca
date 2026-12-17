package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Cat: ImageVector
    get() {
        if (_Cat != null) {
            return _Cat!!
        }
        _Cat = ImageVector.Builder(
            name = "Cat",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220.59f, 36.94f)
                arcToRelative(11.83f, 11.83f, 0f, false, false, -13.08f, 2.61f)
                lineToRelative(-0.19f, 0.2f)
                lineTo(187.77f, 62.24f)
                arcToRelative(107.1f, 107.1f, 0f, false, false, -119.54f, 0f)
                lineTo(48.68f, 39.75f)
                lineToRelative(-0.19f, -0.2f)
                arcTo(12f, 12f, 0f, false, false, 28f, 48f)
                verticalLineToRelative(88f)
                curveToRelative(0f, 50.72f, 44.86f, 92f, 100f, 92f)
                reflectiveCurveToRelative(100f, -41.27f, 100f, -92f)
                verticalLineTo(48f)
                arcTo(11.82f, 11.82f, 0f, false, false, 220.59f, 36.94f)
                close()
                moveTo(220f, 136f)
                curveToRelative(0f, 45.09f, -39.12f, 82f, -88f, 83.91f)
                verticalLineTo(193.66f)
                lineToRelative(14.83f, -14.83f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, -5.65f)
                lineTo(128f, 186.35f)
                lineToRelative(-13.17f, -13.17f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, 5.65f)
                lineTo(124f, 193.66f)
                verticalLineToRelative(26.26f)
                curveTo(75.12f, 218f, 36f, 181.1f, 36f, 136f)
                verticalLineTo(48f)
                arcToRelative(3.93f, 3.93f, 0f, false, true, 2.47f, -3.7f)
                arcToRelative(4.39f, 4.39f, 0f, false, true, 1.6f, -0.31f)
                arcToRelative(3.77f, 3.77f, 0f, false, true, 2.67f, 1.1f)
                lineTo(64.58f, 70.23f)
                arcToRelative(4f, 4f, 0f, false, false, 5.4f, 0.59f)
                arcTo(94f, 94f, 0f, false, true, 92f, 58.74f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(56f)
                arcToRelative(100.07f, 100.07f, 0f, false, true, 24f, -3.93f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(52.09f)
                arcTo(100.07f, 100.07f, 0f, false, true, 156f, 56f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(58.74f)
                arcToRelative(94f, 94f, 0f, false, true, 22f, 12.08f)
                arcToRelative(4f, 4f, 0f, false, false, 5.4f, -0.59f)
                lineToRelative(21.84f, -25.11f)
                arcTo(4f, 4f, 0f, false, true, 220f, 48f)
                close()
                moveTo(92f, 140f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 92f, 140f)
                close()
                moveToRelative(88f, 0f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 180f, 140f)
                close()
            }
        }.build()
        return _Cat!!
    }

@Suppress("ObjectPropertyName")
private var _Cat: ImageVector? = null
