package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Fan: ImageVector
    get() {
        if (_Fan != null) {
            return _Fan!!
        }
        _Fan = ImageVector.Builder(
            name = "Fan",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236.85f, 134f)
                arcToRelative(64f, 64f, 0f, false, false, -87.43f, -42.11f)
                lineToRelative(14.22f, -56.77f)
                arcToRelative(12f, 12f, 0f, false, false, -5.17f, -13f)
                arcTo(64f, 64f, 0f, false, false, 86f, 127.52f)
                lineTo(29.72f, 143.59f)
                arcToRelative(12f, 12f, 0f, false, false, -8.69f, 11f)
                arcToRelative(64f, 64f, 0f, false, false, 127.56f, 10f)
                lineToRelative(42f, 40.7f)
                arcToRelative(12f, 12f, 0f, false, false, 13.86f, 2f)
                arcTo(64f, 64f, 0f, false, false, 236.85f, 134f)
                close()
                moveTo(116f, 128f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 116f, 128f)
                close()
                moveToRelative(8f, -92f)
                arcToRelative(40f, 40f, 0f, false, true, 14f, 2.53f)
                lineTo(124.6f, 92.17f)
                arcToRelative(36f, 36f, 0f, false, false, -25.85f, 14.88f)
                arcTo(40f, 40f, 0f, false, true, 124f, 36f)
                close()
                moveTo(105f, 192.1f)
                arcTo(40f, 40f, 0f, false, true, 45.5f, 164f)
                lineToRelative(53.18f, -15.19f)
                arcToRelative(36f, 36f, 0f, false, false, 25.8f, 15f)
                arcTo(39.84f, 39.84f, 0f, false, true, 105f, 192.1f)
                close()
                moveToRelative(104.7f, -21.56f)
                arcToRelative(39.92f, 39.92f, 0f, false, true, -9.21f, 10.89f)
                lineTo(160.73f, 143f)
                arcToRelative(35.9f, 35.9f, 0f, false, false, 0.05f, -29.83f)
                arcToRelative(40f, 40f, 0f, false, true, 48.89f, 57.4f)
                close()
            }
        }.build()
        return _Fan!!
    }

@Suppress("ObjectPropertyName")
private var _Fan: ImageVector? = null
