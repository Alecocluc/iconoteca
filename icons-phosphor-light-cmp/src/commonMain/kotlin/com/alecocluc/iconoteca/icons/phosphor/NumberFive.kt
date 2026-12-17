package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NumberFive: ImageVector
    get() {
        if (_NumberFive != null) {
            return _NumberFive!!
        }
        _NumberFive = ImageVector.Builder(
            name = "NumberFive",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(174f, 160f)
                arcToRelative(54f, 54f, 0f, false, true, -90f, 40.25f)
                arcToRelative(6f, 6f, 0f, true, true, 8f, -8.94f)
                arcTo(42f, 42f, 0f, true, false, 92.8f, 128f)
                arcTo(6f, 6f, 0f, false, true, 83f, 122.25f)
                lineTo(98.12f, 46.82f)
                arcTo(6f, 6f, 0f, false, true, 104f, 42f)
                horizontalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(108.92f)
                lineTo(97.54f, 110.89f)
                arcTo(54f, 54f, 0f, false, true, 174f, 160f)
                close()
            }
        }.build()
        return _NumberFive!!
    }

@Suppress("ObjectPropertyName")
private var _NumberFive: ImageVector? = null
