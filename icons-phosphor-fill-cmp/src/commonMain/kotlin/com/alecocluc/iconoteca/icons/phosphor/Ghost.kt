package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Ghost: ImageVector
    get() {
        if (_Ghost != null) {
            return _Ghost!!
        }
        _Ghost = ImageVector.Builder(
            name = "Ghost",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcToRelative(96.11f, 96.11f, 0f, false, false, -96f, 96f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 13.07f, 6.19f)
                lineToRelative(24.26f, -19.85f)
                lineTo(93.6f, 222.19f)
                arcToRelative(8f, 8f, 0f, false, false, 10.13f, 0f)
                lineTo(128f, 202.34f)
                lineToRelative(24.27f, 19.85f)
                arcToRelative(8f, 8f, 0f, false, false, 10.13f, 0f)
                lineToRelative(24.27f, -19.85f)
                lineToRelative(24.26f, 19.85f)
                arcTo(8f, 8f, 0f, false, false, 224f, 216f)
                verticalLineTo(120f)
                arcTo(96.11f, 96.11f, 0f, false, false, 128f, 24f)
                close()
                moveTo(100f, 128f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 100f, 128f)
                close()
                moveToRelative(56f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 156f, 128f)
                close()
            }
        }.build()
        return _Ghost!!
    }

@Suppress("ObjectPropertyName")
private var _Ghost: ImageVector? = null
