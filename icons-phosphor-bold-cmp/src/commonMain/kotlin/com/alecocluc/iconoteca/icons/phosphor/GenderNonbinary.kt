package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.GenderNonbinary: ImageVector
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
                moveTo(140f, 93f)
                verticalLineTo(69.2f)
                lineToRelative(21.83f, 13.09f)
                arcToRelative(12f, 12f, 0f, true, false, 12.34f, -20.58f)
                lineTo(151.32f, 48f)
                lineToRelative(22.85f, -13.71f)
                arcToRelative(12f, 12f, 0f, false, false, -12.34f, -20.58f)
                lineTo(128f, 34f)
                lineTo(94.17f, 13.71f)
                arcTo(12f, 12f, 0f, false, false, 81.83f, 34.29f)
                lineTo(104.68f, 48f)
                lineTo(81.83f, 61.71f)
                arcTo(12f, 12f, 0f, true, false, 94.17f, 82.29f)
                lineTo(116f, 69.2f)
                verticalLineTo(93f)
                arcToRelative(76f, 76f, 0f, true, false, 24f, 0f)
                close()
                moveTo(128f, 220f)
                arcToRelative(52f, 52f, 0f, true, true, 52f, -52f)
                arcTo(52.06f, 52.06f, 0f, false, true, 128f, 220f)
                close()
            }
        }.build()
        return _GenderNonbinary!!
    }

@Suppress("ObjectPropertyName")
private var _GenderNonbinary: ImageVector? = null
