package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ArrowBackIosNew: ImageVector
    get() {
        if (_ArrowBackIosNew != null) {
            return _ArrowBackIosNew!!
        }
        _ArrowBackIosNew = ImageVector.Builder(
            name = "ArrowBackIosNew",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.77f, 3.77f)
                lineTo(16f, 2f)
                lineTo(6f, 12f)
                lineToRelative(10f, 10f)
                lineToRelative(1.77f, -1.77f)
                lineTo(9.54f, 12f)
                close()
            }
        }.build()
        return _ArrowBackIosNew!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBackIosNew: ImageVector? = null
