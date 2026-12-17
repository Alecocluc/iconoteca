package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Sneaker: ImageVector
    get() {
        if (_Sneaker != null) {
            return _Sneaker!!
        }
        _Sneaker = ImageVector.Builder(
            name = "Sneaker",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(248f, 167.06f)
                verticalLineTo(168f)
                horizontalLineTo(32f)
                verticalLineTo(75.54f)
                arcTo(8f, 8f, 0f, false, true, 37.27f, 68f)
                lineTo(113f, 40.48f)
                arcToRelative(8f, 8f, 0f, false, true, 10f, 4.27f)
                lineTo(146.27f, 99.1f)
                arcToRelative(32f, 32f, 0f, false, false, 19.12f, 17.36f)
                lineToRelative(60.73f, 20.25f)
                arcTo(32f, 32f, 0f, false, true, 248f, 167.06f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228.65f, 129.11f)
                lineToRelative(-60.73f, -20.24f)
                arcToRelative(24f, 24f, 0f, false, true, -14.32f, -13f)
                lineTo(130.39f, 41.6f)
                reflectiveCurveToRelative(0f, -0.07f, 0f, -0.1f)
                arcTo(16f, 16f, 0f, false, false, 110.25f, 33f)
                lineTo(34.53f, 60.49f)
                arcTo(16.05f, 16.05f, 0f, false, false, 24f, 75.53f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(240f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(167.06f)
                arcTo(40f, 40f, 0f, false, false, 228.65f, 129.11f)
                close()
                moveTo(40f, 75.53f)
                lineTo(115.72f, 48f)
                lineToRelative(7.11f, 16.63f)
                lineToRelative(-21.56f, 7.85f)
                arcTo(8f, 8f, 0f, false, false, 104f, 88f)
                arcToRelative(7.91f, 7.91f, 0f, false, false, 2.73f, -0.49f)
                lineToRelative(22.4f, -8.14f)
                lineToRelative(4.74f, 11.07f)
                lineToRelative(-16.6f, 6f)
                arcTo(8f, 8f, 0f, false, false, 120f, 112f)
                arcToRelative(7.91f, 7.91f, 0f, false, false, 2.73f, -0.49f)
                lineToRelative(17.6f, -6.4f)
                arcToRelative(40.06f, 40.06f, 0f, false, false, 7.68f, 10f)
                lineToRelative(-14.74f, 5.36f)
                arcTo(8f, 8f, 0f, false, false, 136f, 136f)
                arcToRelative(8.14f, 8.14f, 0f, false, false, 2.73f, -0.48f)
                lineToRelative(28f, -10.18f)
                lineToRelative(56.87f, 18.95f)
                arcTo(24f, 24f, 0f, false, true, 238.93f, 160f)
                horizontalLineTo(40f)
                close()
                moveTo(240f, 192f)
                horizontalLineTo(40f)
                verticalLineTo(176f)
                horizontalLineTo(240f)
                close()
            }
        }.build()
        return _Sneaker!!
    }

@Suppress("ObjectPropertyName")
private var _Sneaker: ImageVector? = null
