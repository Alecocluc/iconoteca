package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Carpenter: ImageVector
    get() {
        if (_Carpenter != null) {
            return _Carpenter!!
        }
        _Carpenter = ImageVector.Builder(
            name = "Carpenter",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.73f, 14.23f)
                lineTo(7f, 1.5f)
                lineTo(3.11f, 5.39f)
                lineToRelative(8.13f, 11.67f)
                curveToRelative(-0.78f, 0.78f, -0.78f, 2.05f, 0f, 2.83f)
                lineToRelative(1.41f, 1.41f)
                curveToRelative(0.78f, 0.78f, 2.05f, 0.78f, 2.83f, 0f)
                lineToRelative(4.24f, -4.24f)
                curveToRelative(0.79f, -0.78f, 0.79f, -2.05f, 0.01f, -2.83f)
                close()
                moveToRelative(-5.66f, 5.65f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(4.24f, -4.24f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(-4.24f, 4.24f)
                close()
            }
        }.build()
        return _Carpenter!!
    }

@Suppress("ObjectPropertyName")
private var _Carpenter: ImageVector? = null
