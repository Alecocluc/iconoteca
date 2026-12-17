package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.LightningA: ImageVector
    get() {
        if (_LightningA != null) {
            return _LightningA!!
        }
        _LightningA = ImageVector.Builder(
            name = "LightningA",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(179.76f, 110.75f)
                arcToRelative(12f, 12f, 0f, false, false, -6.85f, -8.56f)
                lineTo(126f, 81.12f)
                lineToRelative(12.9f, -54.35f)
                arcToRelative(12f, 12f, 0f, false, false, -20.48f, -10.92f)
                lineTo(23.19f, 118.7f)
                arcToRelative(12f, 12f, 0f, false, false, 3.89f, 19.1f)
                lineToRelative(47f, 21.08f)
                lineTo(61.12f, 213.22f)
                arcToRelative(12f, 12f, 0f, false, false, 20.49f, 10.93f)
                lineTo(176.8f, 121.29f)
                arcTo(12f, 12f, 0f, false, false, 179.76f, 110.75f)
                close()
                moveTo(95f, 174.31f)
                lineToRelative(4.64f, -19.54f)
                arcToRelative(12f, 12f, 0f, false, false, -6.76f, -13.72f)
                lineToRelative(-40.76f, -18.3f)
                lineTo(105f, 65.69f)
                lineToRelative(-4.64f, 19.54f)
                arcTo(12f, 12f, 0f, false, false, 107.08f, 99f)
                lineToRelative(40.77f, 18.3f)
                close()
                moveToRelative(147.7f, 36.32f)
                lineToRelative(-36f, -72f)
                arcToRelative(12f, 12f, 0f, false, false, -21.47f, 0f)
                lineToRelative(-36f, 72f)
                arcToRelative(12f, 12f, 0f, true, false, 21.46f, 10.73f)
                lineTo(177.41f, 208f)
                horizontalLineToRelative(37.17f)
                lineToRelative(6.68f, 13.36f)
                arcToRelative(12f, 12f, 0f, true, false, 21.47f, -10.73f)
                close()
                moveTo(189.41f, 184f)
                lineTo(196f, 170.83f)
                lineTo(202.58f, 184f)
                close()
            }
        }.build()
        return _LightningA!!
    }

@Suppress("ObjectPropertyName")
private var _LightningA: ImageVector? = null
