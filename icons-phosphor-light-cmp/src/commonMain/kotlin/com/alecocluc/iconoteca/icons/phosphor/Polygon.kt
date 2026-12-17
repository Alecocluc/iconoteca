package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Polygon: ImageVector
    get() {
        if (_Polygon != null) {
            return _Polygon!!
        }
        _Polygon = ImageVector.Builder(
            name = "Polygon",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.23f, 50.78f)
                arcToRelative(30f, 30f, 0f, false, false, -42.44f, 0f)
                horizontalLineToRelative(0f)
                arcToRelative(29.82f, 29.82f, 0f, false, false, -5.56f, 7.69f)
                lineToRelative(-31.31f, -8.54f)
                arcTo(30f, 30f, 0f, false, false, 98.78f, 26.77f)
                horizontalLineToRelative(0f)
                arcTo(30.09f, 30.09f, 0f, false, false, 94.13f, 63.2f)
                lineTo(57.83f, 95.87f)
                arcToRelative(30.07f, 30.07f, 0f, false, false, -39.06f, 2.91f)
                horizontalLineToRelative(0f)
                arcToRelative(30f, 30f, 0f, false, false, 41.38f, 43.44f)
                lineToRelative(72.6f, 53.25f)
                arcToRelative(30f, 30f, 0f, true, false, 48.47f, -8.68f)
                arcToRelative(29.65f, 29.65f, 0f, false, false, -5.77f, -4.5f)
                lineToRelative(28.44f, -80.59f)
                arcTo(31.57f, 31.57f, 0f, false, false, 208f, 102f)
                arcToRelative(30f, 30f, 0f, false, false, 21.22f, -51.2f)
                close()
                moveToRelative(-122f, -15.52f)
                arcToRelative(18f, 18f, 0f, true, true, 0f, 25.46f)
                arcTo(18f, 18f, 0f, false, true, 107.27f, 35.26f)
                close()
                moveToRelative(-80f, 97.47f)
                arcToRelative(18f, 18f, 0f, true, true, 25.46f, 0f)
                arcTo(18f, 18f, 0f, false, true, 27.26f, 132.73f)
                close()
                moveToRelative(145.47f, 88f)
                arcToRelative(18f, 18f, 0f, true, true, 0f, -25.46f)
                arcTo(18f, 18f, 0f, false, true, 172.73f, 220.74f)
                close()
                moveToRelative(-8.61f, -42.43f)
                arcToRelative(30f, 30f, 0f, false, false, -24.27f, 7.48f)
                lineTo(67.24f, 132.54f)
                arcToRelative(30.14f, 30.14f, 0f, false, false, -1.38f, -27.75f)
                lineToRelative(36.3f, -32.67f)
                arcToRelative(30f, 30f, 0f, false, false, 44.62f, -10.61f)
                lineToRelative(31.31f, 8.54f)
                arcToRelative(30f, 30f, 0f, false, false, 8.7f, 23.16f)
                arcToRelative(30.47f, 30.47f, 0f, false, false, 5.78f, 4.51f)
                close()
                moveToRelative(56.62f, -93.59f)
                arcToRelative(18f, 18f, 0f, true, true, 0f, -25.46f)
                arcTo(18f, 18f, 0f, false, true, 220.74f, 84.72f)
                close()
            }
        }.build()
        return _Polygon!!
    }

@Suppress("ObjectPropertyName")
private var _Polygon: ImageVector? = null
