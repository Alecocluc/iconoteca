package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.SkipBackCircle: ImageVector
    get() {
        if (_SkipBackCircle != null) {
            return _SkipBackCircle!!
        }
        _SkipBackCircle = ImageVector.Builder(
            name = "SkipBackCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(40f, 144f)
                arcToRelative(8f, 8f, 0f, false, true, -12.65f, 6.51f)
                lineTo(104f, 137.83f)
                verticalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(30.17f)
                lineToRelative(51.35f, -36.68f)
                arcTo(8f, 8f, 0f, false, true, 168f, 88f)
                close()
            }
        }.build()
        return _SkipBackCircle!!
    }

@Suppress("ObjectPropertyName")
private var _SkipBackCircle: ImageVector? = null
