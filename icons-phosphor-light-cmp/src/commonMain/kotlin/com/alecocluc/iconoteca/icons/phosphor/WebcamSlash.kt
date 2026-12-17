package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.WebcamSlash: ImageVector
    get() {
        if (_WebcamSlash != null) {
            return _WebcamSlash!!
        }
        _WebcamSlash = ImageVector.Builder(
            name = "WebcamSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212.44f, 212f)
                lineTo(52.44f, 36f)
                arcTo(6f, 6f, 0f, false, false, 43.56f, 44f)
                lineTo(61.31f, 63.56f)
                arcTo(78f, 78f, 0f, false, false, 122f, 181.75f)
                verticalLineTo(202f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(198.07f)
                lineToRelative(5.49f, 6f)
                arcToRelative(6f, 6f, 0f, false, false, 8.88f, -8.08f)
                close()
                moveToRelative(-91.67f, -83f)
                arcToRelative(26.05f, 26.05f, 0f, false, true, -18.31f, -20.15f)
                close()
                moveTo(62f, 104f)
                arcToRelative(65.6f, 65.6f, 0f, false, true, 7.78f, -31.12f)
                lineTo(90.85f, 96.06f)
                arcTo(38f, 38f, 0f, false, false, 128f, 142f)
                arcToRelative(37.59f, 37.59f, 0f, false, false, 4.38f, -0.26f)
                lineToRelative(21.06f, 23.17f)
                arcTo(66f, 66f, 0f, false, true, 62f, 104f)
                close()
                moveToRelative(72f, 98f)
                verticalLineTo(181.76f)
                arcToRelative(78.27f, 78.27f, 0f, false, false, 27.93f, -7.51f)
                lineTo(187.16f, 202f)
                close()
                moveTo(87.26f, 44.32f)
                arcToRelative(6f, 6f, 0f, false, true, 2.26f, -8.18f)
                arcTo(78f, 78f, 0f, false, true, 191.89f, 148.75f)
                arcToRelative(6f, 6f, 0f, true, true, -9.82f, -6.89f)
                arcTo(66f, 66f, 0f, false, false, 95.44f, 46.57f)
                arcTo(6f, 6f, 0f, false, true, 87.26f, 44.32f)
                close()
                moveToRelative(65.47f, 67.73f)
                arcToRelative(26f, 26f, 0f, false, false, -30.4f, -33.43f)
                arcToRelative(6f, 6f, 0f, true, true, -2.6f, -11.72f)
                arcToRelative(38f, 38f, 0f, false, true, 44.41f, 48.86f)
                arcToRelative(6f, 6f, 0f, false, true, -11.41f, -3.71f)
                close()
            }
        }.build()
        return _WebcamSlash!!
    }

@Suppress("ObjectPropertyName")
private var _WebcamSlash: ImageVector? = null
