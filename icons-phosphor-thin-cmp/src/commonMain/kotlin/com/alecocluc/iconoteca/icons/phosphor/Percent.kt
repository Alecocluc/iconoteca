package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Percent: ImageVector
    get() {
        if (_Percent != null) {
            return _Percent!!
        }
        _Percent = ImageVector.Builder(
            name = "Percent",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(202.83f, 58.81f)
                lineToRelative(-144f, 144f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineToRelative(144f, -144f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, 5.65f)
                close()
                moveTo(53.37f, 98.62f)
                arcTo(32f, 32f, 0f, true, true, 76f, 108f)
                arcTo(31.82f, 31.82f, 0f, false, true, 53.37f, 98.62f)
                close()
                moveTo(52f, 76f)
                arcToRelative(24f, 24f, 0f, true, false, 7f, -17f)
                arcTo(23.85f, 23.85f, 0f, false, false, 52f, 76f)
                close()
                moveTo(212f, 180f)
                arcToRelative(32f, 32f, 0f, true, true, -9.37f, -22.63f)
                arcTo(31.82f, 31.82f, 0f, false, true, 212f, 180f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, -7f, 17f)
                arcTo(23.89f, 23.89f, 0f, false, false, 204f, 180f)
                close()
            }
        }.build()
        return _Percent!!
    }

@Suppress("ObjectPropertyName")
private var _Percent: ImageVector? = null
