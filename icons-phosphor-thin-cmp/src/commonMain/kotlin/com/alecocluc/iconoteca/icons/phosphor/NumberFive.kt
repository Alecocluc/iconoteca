package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NumberFive: ImageVector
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
                moveTo(172f, 160f)
                arcToRelative(52f, 52f, 0f, false, true, -86.67f, 38.76f)
                arcToRelative(4f, 4f, 0f, true, true, 5.34f, -6f)
                arcToRelative(44f, 44f, 0f, true, false, 0.84f, -66.33f)
                arcTo(4f, 4f, 0f, false, true, 85f, 122.64f)
                lineToRelative(15.09f, -75.42f)
                arcTo(4f, 4f, 0f, false, true, 104f, 44f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(107.28f)
                lineTo(94.77f, 114.53f)
                arcTo(52f, 52f, 0f, false, true, 172f, 160f)
                close()
            }
        }.build()
        return _NumberFive!!
    }

@Suppress("ObjectPropertyName")
private var _NumberFive: ImageVector? = null
