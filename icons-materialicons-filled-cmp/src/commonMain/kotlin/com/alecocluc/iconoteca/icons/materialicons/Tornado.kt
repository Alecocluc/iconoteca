package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Tornado: ImageVector
    get() {
        if (_Tornado != null) {
            return _Tornado!!
        }
        _Tornado = ImageVector.Builder(
            name = "Tornado",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.11f, 8f)
                lineTo(23f, 3f)
                horizontalLineTo(1f)
                lineToRelative(2.89f, 5f)
                close()
                moveTo(7.95f, 15f)
                lineTo(12f, 22f)
                lineToRelative(4.05f, -7f)
                close()
                moveToRelative(11f, -5f)
                horizontalLineTo(5.05f)
                lineToRelative(1.74f, 3f)
                horizontalLineToRelative(10.42f)
                close()
            }
        }.build()
        return _Tornado!!
    }

@Suppress("ObjectPropertyName")
private var _Tornado: ImageVector? = null
