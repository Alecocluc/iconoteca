package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.BellSlash: ImageVector
    get() {
        if (_BellSlash != null) {
            return _BellSlash!!
        }
        _BellSlash = ImageVector.Builder(
            name = "BellSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(53.94f, 34.62f)
                arcTo(8f, 8f, 0f, true, false, 42.1f, 45.38f)
                lineTo(58.84f, 63.8f)
                arcTo(79.49f, 79.49f, 0f, false, false, 48f, 104f)
                curveToRelative(0f, 35.34f, -8.27f, 62.38f, -13.82f, 71.94f)
                arcTo(16f, 16f, 0f, false, false, 48f, 200f)
                horizontalLineTo(88.82f)
                arcToRelative(40f, 40f, 0f, false, false, 78.39f, 0f)
                horizontalLineToRelative(15.45f)
                lineToRelative(19.44f, 21.38f)
                arcToRelative(8f, 8f, 0f, true, false, 11.84f, -10.76f)
                close()
                moveTo(128f, 216f)
                arcToRelative(24f, 24f, 0f, false, true, -22.63f, -16f)
                horizontalLineToRelative(45.25f)
                arcTo(24f, 24f, 0f, false, true, 128f, 216f)
                close()
                moveToRelative(87.29f, -37.41f)
                arcToRelative(8f, 8f, 0f, false, true, -10.14f, -1.41f)
                lineTo(86.58f, 46.74f)
                arcToRelative(8f, 8f, 0f, false, true, 2f, -12.34f)
                arcTo(80f, 80f, 0f, false, true, 208f, 104f)
                curveToRelative(0f, 35.35f, 8f, 58.59f, 10.51f, 64.88f)
                arcTo(8f, 8f, 0f, false, true, 215.31f, 178.59f)
                close()
            }
        }.build()
        return _BellSlash!!
    }

@Suppress("ObjectPropertyName")
private var _BellSlash: ImageVector? = null
