package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Polygon: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(137f, 65f)
                arcTo(24f, 24f, 0f, true, true, 137f, 31f)
                arcTo(24f, 24f, 0f, false, true, 137f, 65f)
                close()
                moveTo(23f, 103f)
                arcTo(24f, 24f, 0f, true, false, 57f, 103f)
                arcTo(24f, 24f, 0f, false, false, 23f, 103f)
                close()
                moveToRelative(120f, 88f)
                arcTo(24f, 24f, 0f, true, false, 177f, 191f)
                arcTo(24f, 24f, 0f, false, false, 143f, 191f)
                close()
                moveTo(225f, 55f)
                arcTo(24f, 24f, 0f, true, false, 225f, 89f)
                arcTo(24f, 24f, 0f, false, false, 225f, 55f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230.64f, 49.36f)
                arcToRelative(32f, 32f, 0f, false, false, -45.26f, 0f)
                horizontalLineToRelative(0f)
                arcToRelative(31.9f, 31.9f, 0f, false, false, -5.16f, 6.76f)
                lineTo(152f, 48.42f)
                arcTo(32f, 32f, 0f, false, false, 97.37f, 25.36f)
                horizontalLineToRelative(0f)
                arcToRelative(32.06f, 32.06f, 0f, false, false, -5.76f, 37.41f)
                lineTo(57.67f, 93.32f)
                arcToRelative(32.05f, 32.05f, 0f, false, false, -40.31f, 4.05f)
                horizontalLineToRelative(0f)
                arcToRelative(32f, 32f, 0f, false, false, 42.89f, 47.41f)
                lineToRelative(70f, 51.36f)
                arcToRelative(32f, 32f, 0f, true, false, 47.57f, -14.69f)
                lineToRelative(27.39f, -77.59f)
                quadToRelative(1.38f, 0.12f, 2.76f, 0.12f)
                arcToRelative(32f, 32f, 0f, false, false, 22.63f, -54.62f)
                close()
                moveToRelative(-122f, -12.69f)
                horizontalLineToRelative(0f)
                arcToRelative(16f, 16f, 0f, true, true, 0f, 22.64f)
                arcTo(16f, 16f, 0f, false, true, 108.68f, 36.67f)
                close()
                moveToRelative(-80f, 94.65f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, -22.64f)
                horizontalLineToRelative(0f)
                arcToRelative(16f, 16f, 0f, true, true, 0f, 22.64f)
                close()
                moveToRelative(142.65f, 88f)
                arcToRelative(16f, 16f, 0f, false, true, -22.63f, -22.63f)
                horizontalLineToRelative(0f)
                arcToRelative(16f, 16f, 0f, true, true, 22.63f, 22.63f)
                close()
                moveToRelative(-8.55f, -43.18f)
                arcToRelative(32f, 32f, 0f, false, false, -23f, 7.08f)
                lineToRelative(-70f, -51.36f)
                arcToRelative(32.17f, 32.17f, 0f, false, false, -1.34f, -26.65f)
                lineToRelative(33.95f, -30.55f)
                arcToRelative(32f, 32f, 0f, false, false, 45.47f, -10.81f)
                lineTo(176f, 71.56f)
                arcToRelative(32f, 32f, 0f, false, false, 14.12f, 27f)
                close()
                moveToRelative(56.56f, -92.84f)
                arcTo(16f, 16f, 0f, true, true, 196.7f, 60.68f)
                horizontalLineToRelative(0f)
                arcToRelative(16f, 16f, 0f, false, true, 22.63f, 22.63f)
                close()
            }
        }.build()
        return _Polygon!!
    }

@Suppress("ObjectPropertyName")
private var _Polygon: ImageVector? = null
