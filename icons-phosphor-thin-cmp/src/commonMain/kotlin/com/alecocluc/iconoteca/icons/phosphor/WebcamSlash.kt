package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.WebcamSlash: ImageVector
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
                moveTo(211f, 213.31f)
                lineTo(51f, 37.31f)
                arcTo(4f, 4f, 0f, false, false, 45f, 42.69f)
                lineTo(63.8f, 63.32f)
                arcTo(76f, 76f, 0f, false, false, 124f, 179.89f)
                verticalLineTo(204f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(199f)
                lineToRelative(6.08f, 6.69f)
                arcToRelative(4f, 4f, 0f, true, false, 5.92f, -5.38f)
                close()
                moveTo(100f, 103.18f)
                lineToRelative(26.14f, 28.75f)
                arcTo(28f, 28f, 0f, false, true, 100f, 104f)
                curveTo(100f, 103.73f, 100f, 103.45f, 100f, 103.18f)
                close()
                moveTo(60f, 104f)
                arcToRelative(67.62f, 67.62f, 0f, false, true, 9.4f, -34.52f)
                lineTo(93f, 95.48f)
                arcToRelative(36f, 36f, 0f, false, false, 40.13f, 44.14f)
                lineToRelative(23.63f, 26f)
                arcTo(68f, 68f, 0f, false, true, 60f, 104f)
                close()
                moveToRelative(72f, 100f)
                verticalLineTo(179.89f)
                arcToRelative(76.09f, 76.09f, 0f, false, false, 30.39f, -8.11f)
                lineTo(191.69f, 204f)
                close()
                moveTo(89f, 43.33f)
                arcToRelative(4f, 4f, 0f, false, true, 1.5f, -5.45f)
                arcTo(76f, 76f, 0f, false, true, 190.26f, 147.6f)
                arcToRelative(4f, 4f, 0f, true, true, -6.55f, -4.59f)
                arcTo(68f, 68f, 0f, false, false, 94.46f, 44.83f)
                arcTo(4f, 4f, 0f, false, true, 89f, 43.33f)
                close()
                moveToRelative(65.63f, 69.34f)
                arcToRelative(28f, 28f, 0f, false, false, -32.73f, -36f)
                arcToRelative(4f, 4f, 0f, false, true, -1.74f, -7.81f)
                arcToRelative(36f, 36f, 0f, false, true, 42.08f, 46.28f)
                arcToRelative(4f, 4f, 0f, false, true, -3.8f, 2.77f)
                arcToRelative(4.12f, 4.12f, 0f, false, true, -1.24f, -0.2f)
                arcTo(4f, 4f, 0f, false, true, 154.63f, 112.67f)
                close()
            }
        }.build()
        return _WebcamSlash!!
    }

@Suppress("ObjectPropertyName")
private var _WebcamSlash: ImageVector? = null
