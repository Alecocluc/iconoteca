package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Volleyball: ImageVector
    get() {
        if (_Volleyball != null) {
            return _Volleyball!!
        }
        _Volleyball = ImageVector.Builder(
            name = "Volleyball",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(83.37f, 135.89f)
                arcToRelative(90f, 90f, 0f, false, true, -97.85f, 3.18f)
                lineTo(131.46f, 134f)
                horizontalLineTo(217.8f)
                arcTo(89.49f, 89.49f, 0f, false, true, 211.37f, 161.89f)
                close()
                moveTo(88.3f, 47.24f)
                arcToRelative(89.54f, 89.54f, 0f, false, true, 27.35f, -8.39f)
                arcTo(90f, 90f, 0f, false, true, 167.34f, 122f)
                horizontalLineTo(131.46f)
                close()
                moveTo(217.8f, 122f)
                horizontalLineTo(179.34f)
                arcTo(102.12f, 102.12f, 0f, false, false, 138.5f, 38.62f)
                arcTo(90.15f, 90.15f, 0f, false, true, 217.8f, 122f)
                close()
                moveTo(77.92f, 53.26f)
                lineTo(97.13f, 86.53f)
                arcToRelative(102.16f, 102.16f, 0f, false, false, -51.79f, 77.06f)
                arcTo(89.93f, 89.93f, 0f, false, true, 77.92f, 53.26f)
                close()
                moveTo(57f, 183.19f)
                arcToRelative(90f, 90f, 0f, false, true, 46.17f, -86.26f)
                lineTo(121.07f, 128f)
                lineTo(77.92f, 202.74f)
                arcTo(90.59f, 90.59f, 0f, false, true, 57f, 183.19f)
                close()
                moveTo(128f, 218f)
                arcToRelative(89.5f, 89.5f, 0f, false, true, -39.7f, -9.24f)
                lineToRelative(19.22f, -33.29f)
                arcToRelative(102.13f, 102.13f, 0f, false, false, 92.58f, 6.34f)
                arcTo(89.91f, 89.91f, 0f, false, true, 128f, 218f)
                close()
            }
        }.build()
        return _Volleyball!!
    }

@Suppress("ObjectPropertyName")
private var _Volleyball: ImageVector? = null
