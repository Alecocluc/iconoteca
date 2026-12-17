package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.ArrowBackIos: ImageVector
    get() {
        if (_ArrowBackIos != null) {
            return _ArrowBackIos!!
        }
        _ArrowBackIos = ImageVector.Builder(
            name = "ArrowBackIos",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.67f, 3.87f)
                lineTo(9.9f, 2.1f)
                lineTo(0f, 12f)
                lineToRelative(9.9f, 9.9f)
                lineToRelative(1.77f, -1.77f)
                lineTo(3.54f, 12f)
                close()
            }
        }.build()
        return _ArrowBackIos!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBackIos: ImageVector? = null
