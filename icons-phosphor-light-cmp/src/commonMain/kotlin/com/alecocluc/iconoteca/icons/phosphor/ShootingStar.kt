package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ShootingStar: ImageVector
    get() {
        if (_ShootingStar != null) {
            return _ShootingStar!!
        }
        _ShootingStar = ImageVector.Builder(
            name = "ShootingStar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(237.47f, 70.71f)
                arcTo(11.18f, 11.18f, 0f, false, false, 227.74f, 63f)
                lineToRelative(-38.43f, -3.25f)
                lineToRelative(-15f, -35f)
                arcToRelative(11.24f, 11.24f, 0f, false, false, -20.63f, 0f)
                lineToRelative(-15f, 35f)
                lineTo(100.27f, 63f)
                arcToRelative(11.12f, 11.12f, 0f, false, false, -6.36f, 19.54f)
                lineTo(123f, 107.38f)
                lineToRelative(-8.72f, 36.92f)
                arcToRelative(11.09f, 11.09f, 0f, false, false, 4.26f, 11.5f)
                arcToRelative(11.23f, 11.23f, 0f, false, false, 12.42f, 0.6f)
                lineToRelative(33f, -19.64f)
                lineToRelative(33.05f, 19.64f)
                arcToRelative(11.22f, 11.22f, 0f, false, false, 12.42f, -0.6f)
                arcToRelative(11.07f, 11.07f, 0f, false, false, 4.25f, -11.5f)
                lineTo(205f, 107.38f)
                lineToRelative(29.08f, -24.83f)
                arcTo(11.08f, 11.08f, 0f, false, false, 237.47f, 70.71f)
                close()
                moveToRelative(-40.66f, 27.9f)
                arcToRelative(11.05f, 11.05f, 0f, false, false, -3.61f, 11f)
                lineToRelative(8.39f, 35.55f)
                lineToRelative(-31.83f, -18.92f)
                arcToRelative(11.23f, 11.23f, 0f, false, false, -11.52f, 0f)
                lineToRelative(-31.82f, 18.92f)
                lineToRelative(8.38f, -35.56f)
                arcToRelative(11f, 11f, 0f, false, false, -3.6f, -11f)
                lineTo(103.31f, 74.79f)
                lineToRelative(36.85f, -3.12f)
                arcToRelative(11.2f, 11.2f, 0f, false, false, 9.37f, -6.74f)
                lineTo(164f, 31.17f)
                lineToRelative(14.48f, 33.76f)
                arcToRelative(11.19f, 11.19f, 0f, false, false, 9.36f, 6.74f)
                lineToRelative(36.86f, 3.12f)
                close()
                moveTo(84.24f, 124.24f)
                lineToRelative(-56f, 56f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineToRelative(56f, -56f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                close()
                moveToRelative(16f, 47.52f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineToRelative(-56f, 56f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineToRelative(56f, -56f)
                arcTo(6f, 6f, 0f, false, true, 100.24f, 171.76f)
                close()
                moveToRelative(72f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineToRelative(-56f, 56f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineToRelative(56f, -56f)
                arcTo(6f, 6f, 0f, false, true, 172.25f, 171.76f)
                close()
            }
        }.build()
        return _ShootingStar!!
    }

@Suppress("ObjectPropertyName")
private var _ShootingStar: ImageVector? = null
