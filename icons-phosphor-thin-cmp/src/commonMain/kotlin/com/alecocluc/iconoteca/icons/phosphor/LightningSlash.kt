package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.LightningSlash: ImageVector
    get() {
        if (_LightningSlash != null) {
            return _LightningSlash!!
        }
        _LightningSlash = ImageVector.Builder(
            name = "LightningSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(51f, 37.31f)
                arcTo(4f, 4f, 0f, false, false, 45f, 42.69f)
                lineTo(86.77f, 88.6f)
                lineTo(45.08f, 133.27f)
                arcToRelative(4f, 4f, 0f, false, false, 1.52f, 6.47f)
                lineToRelative(60.81f, 22.81f)
                lineTo(92.08f, 239.22f)
                arcToRelative(4f, 4f, 0f, false, false, 6.84f, 3.51f)
                lineToRelative(64.83f, -69.46f)
                lineTo(205f, 218.69f)
                arcToRelative(4f, 4f, 0f, true, false, 5.92f, -5.38f)
                close()
                moveTo(102.68f, 227f)
                lineToRelative(13.24f, -66.2f)
                arcToRelative(4f, 4f, 0f, false, false, -2.52f, -4.53f)
                lineTo(55f, 134.36f)
                lineTo(92.17f, 94.54f)
                lineToRelative(66.18f, 72.79f)
                close()
                moveToRelative(8.71f, -158.9f)
                arcToRelative(4f, 4f, 0f, false, true, -0.2f, -5.65f)
                lineToRelative(45.89f, -49.16f)
                arcToRelative(4f, 4f, 0f, false, true, 6.84f, 3.51f)
                lineTo(148.59f, 93.45f)
                lineToRelative(60.81f, 22.8f)
                arcToRelative(4f, 4f, 0f, false, true, 2.49f, 2.84f)
                arcToRelative(4f, 4f, 0f, false, true, -1f, 3.64f)
                lineToRelative(-22.3f, 23.89f)
                arcToRelative(4f, 4f, 0f, false, true, -5.85f, -5.45f)
                lineTo(201f, 121.64f)
                lineTo(142.6f, 99.74f)
                arcToRelative(4f, 4f, 0f, false, true, -2.52f, -4.52f)
                lineTo(153.32f, 29f)
                lineTo(117f, 67.89f)
                arcTo(4f, 4f, 0f, false, true, 111.39f, 68.08f)
                close()
            }
        }.build()
        return _LightningSlash!!
    }

@Suppress("ObjectPropertyName")
private var _LightningSlash: ImageVector? = null
