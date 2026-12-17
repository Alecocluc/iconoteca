package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GenderNonbinary: ImageVector
    get() {
        if (_GenderNonbinary != null) {
            return _GenderNonbinary!!
        }
        _GenderNonbinary = ImageVector.Builder(
            name = "GenderNonbinary",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(134f, 98.27f)
                verticalLineTo(58.6f)
                lineToRelative(30.91f, 18.54f)
                arcToRelative(6f, 6f, 0f, true, false, 6.18f, -10.28f)
                lineTo(139.66f, 48f)
                lineToRelative(31.43f, -18.85f)
                arcToRelative(6f, 6f, 0f, true, false, -6.18f, -10.29f)
                lineTo(128f, 41f)
                lineTo(91.09f, 18.86f)
                arcToRelative(6f, 6f, 0f, true, false, -6.18f, 10.29f)
                lineTo(116.34f, 48f)
                lineTo(84.91f, 66.86f)
                arcToRelative(6f, 6f, 0f, true, false, 6.18f, 10.28f)
                lineTo(122f, 58.6f)
                verticalLineTo(98.27f)
                arcToRelative(70f, 70f, 0f, true, false, 12f, 0f)
                close()
                moveTo(128f, 226f)
                arcToRelative(58f, 58f, 0f, true, true, 58f, -58f)
                arcTo(58.07f, 58.07f, 0f, false, true, 128f, 226f)
                close()
            }
        }.build()
        return _GenderNonbinary!!
    }

@Suppress("ObjectPropertyName")
private var _GenderNonbinary: ImageVector? = null
