package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NumberOne: ImageVector
    get() {
        if (_NumberOne != null) {
            return _NumberOne!!
        }
        _NumberOne = ImageVector.Builder(
            name = "NumberOne",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 48f)
                verticalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(55.06f)
                lineTo(98.06f, 75.43f)
                arcToRelative(4f, 4f, 0f, false, true, -4.12f, -6.86f)
                lineToRelative(40f, -24f)
                arcTo(4f, 4f, 0f, false, true, 140f, 48f)
                close()
            }
        }.build()
        return _NumberOne!!
    }

@Suppress("ObjectPropertyName")
private var _NumberOne: ImageVector? = null
