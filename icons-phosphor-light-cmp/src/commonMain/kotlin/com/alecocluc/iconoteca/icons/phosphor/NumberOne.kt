package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NumberOne: ImageVector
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
                moveTo(142f, 48f)
                verticalLineTo(208f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(58.6f)
                lineTo(99.09f, 77.14f)
                arcToRelative(6f, 6f, 0f, false, true, -6.18f, -10.29f)
                lineToRelative(40f, -24f)
                arcTo(6f, 6f, 0f, false, true, 142f, 48f)
                close()
            }
        }.build()
        return _NumberOne!!
    }

@Suppress("ObjectPropertyName")
private var _NumberOne: ImageVector? = null
