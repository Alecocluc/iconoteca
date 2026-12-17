package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ArrowForwardIos: ImageVector
    get() {
        if (_ArrowForwardIos != null) {
            return _ArrowForwardIos!!
        }
        _ArrowForwardIos = ImageVector.Builder(
            name = "ArrowForwardIos",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.23f, 20.23f)
                lineTo(8f, 22f)
                lineToRelative(10f, -10f)
                lineTo(8f, 2f)
                lineTo(6.23f, 3.77f)
                lineTo(14.46f, 12f)
                close()
            }
        }.build()
        return _ArrowForwardIos!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowForwardIos: ImageVector? = null
