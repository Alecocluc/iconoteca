package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Person: ImageVector
    get() {
        if (_Person != null) {
            return _Person!!
        }
        _Person = ImageVector.Builder(
            name = "Person",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(221.29f, 131.34f)
                lineTo(176.17f, 80.19f)
                arcTo(36f, 36f, 0f, false, false, 150.55f, 68f)
                arcToRelative(36f, 36f, 0f, true, false, -45.1f, 0f)
                arcTo(36f, 36f, 0f, false, false, 79.83f, 80.19f)
                lineTo(34.71f, 131.34f)
                arcToRelative(24f, 24f, 0f, false, false, 33.7f, 34.16f)
                lineToRelative(6.73f, -5.39f)
                lineTo(61.74f, 211f)
                arcToRelative(24f, 24f, 0f, false, false, 43.74f, 19.69f)
                lineTo(128f, 191.9f)
                lineToRelative(22.52f, 38.79f)
                arcToRelative(23.82f, 23.82f, 0f, false, false, 13.27f, 11.85f)
                arcTo(24f, 24f, 0f, false, false, 194.26f, 211f)
                lineToRelative(-13.4f, -50.89f)
                lineToRelative(6.73f, 5.39f)
                arcToRelative(24f, 24f, 0f, false, false, 33.7f, -34.16f)
                close()
                moveTo(128f, 28f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 128f, 28f)
                close()
                moveToRelative(75f, 119.12f)
                lineToRelative(-35.52f, -28.49f)
                arcToRelative(12f, 12f, 0f, false, false, -19.11f, 12.42f)
                lineTo(171.27f, 218f)
                arcToRelative(12.18f, 12.18f, 0f, false, false, 0.73f, 2f)
                arcToRelative(10.72f, 10.72f, 0f, false, false, -0.5f, -1f)
                lineTo(138.38f, 162f)
                arcToRelative(12f, 12f, 0f, false, false, -20.76f, 0f)
                lineTo(84.5f, 219f)
                arcToRelative(10.72f, 10.72f, 0f, false, false, -0.5f, 1f)
                arcToRelative(13.16f, 13.16f, 0f, false, false, 0.73f, -2f)
                lineToRelative(22.87f, -86.92f)
                arcToRelative(12f, 12f, 0f, false, false, -19.11f, -12.42f)
                lineTo(53f, 147.12f)
                arcToRelative(11.5f, 11.5f, 0f, false, false, -1f, 0.87f)
                curveToRelative(0.18f, -0.17f, 0.35f, -0.36f, 0.52f, -0.54f)
                lineTo(97.83f, 96.06f)
                arcToRelative(12f, 12f, 0f, false, true, 9f, -4.06f)
                horizontalLineToRelative(42.34f)
                arcToRelative(12f, 12f, 0f, false, true, 9f, 4.06f)
                lineToRelative(45.32f, 51.39f)
                curveToRelative(0.17f, 0.18f, 0.34f, 0.37f, 0.52f, 0.54f)
                arcTo(11.5f, 11.5f, 0f, false, false, 203f, 147.12f)
                close()
            }
        }.build()
        return _Person!!
    }

@Suppress("ObjectPropertyName")
private var _Person: ImageVector? = null
