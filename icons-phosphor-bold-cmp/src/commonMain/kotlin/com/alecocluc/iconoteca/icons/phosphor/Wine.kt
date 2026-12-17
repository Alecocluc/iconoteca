package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Wine: ImageVector
    get() {
        if (_Wine != null) {
            return _Wine!!
        }
        _Wine = ImageVector.Builder(
            name = "Wine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(209.17f, 94.54f)
                lineTo(187.39f, 20.61f)
                arcTo(12f, 12f, 0f, false, false, 175.89f, 12f)
                horizontalLineTo(80.11f)
                arcToRelative(12f, 12f, 0f, false, false, -11.5f, 8.61f)
                lineTo(46.83f, 94.54f)
                arcToRelative(67.45f, 67.45f, 0f, false, false, 18.53f, 68.72f)
                arcTo(91.32f, 91.32f, 0f, false, false, 116f, 187.2f)
                verticalLineTo(220f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(140f)
                verticalLineTo(187.2f)
                arcToRelative(91.32f, 91.32f, 0f, false, false, 50.65f, -23.94f)
                arcTo(67.45f, 67.45f, 0f, false, false, 209.17f, 94.54f)
                close()
                moveTo(89.08f, 36f)
                horizontalLineToRelative(77.84f)
                lineTo(185.3f, 98.41f)
                curveToRelative(-10.88f, 2.8f, -28.05f, 3f, -51.88f, -9.12f)
                curveTo(110.68f, 77.78f, 91.92f, 75f, 77.24f, 76.22f)
                close()
                moveTo(128f, 164f)
                arcToRelative(67.5f, 67.5f, 0f, false, true, -46.26f, -18.27f)
                arcToRelative(43.55f, 43.55f, 0f, false, true, -12f, -43.89f)
                curveToRelative(18.44f, -5.33f, 38.64f, 1.66f, 52.87f, 8.87f)
                curveToRelative(11.55f, 5.85f, 30.18f, 13.28f, 50.26f, 13.28f)
                arcToRelative(74.15f, 74.15f, 0f, false, false, 14.29f, -1.35f)
                arcToRelative(43.2f, 43.2f, 0f, false, true, -12.87f, 23.09f)
                arcTo(67.5f, 67.5f, 0f, false, true, 128f, 164f)
                close()
            }
        }.build()
        return _Wine!!
    }

@Suppress("ObjectPropertyName")
private var _Wine: ImageVector? = null
