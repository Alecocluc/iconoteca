package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.StarRate: ImageVector
    get() {
        if (_StarRate != null) {
            return _StarRate!!
        }
        _StarRate = ImageVector.Builder(
            name = "StarRate",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.43f, 10f)
                lineTo(12f, 2f)
                lineToRelative(-2.43f, 8f)
                horizontalLineTo(2f)
                lineToRelative(6.18f, 4.41f)
                lineTo(5.83f, 22f)
                lineTo(12f, 17.31f)
                lineTo(18.18f, 22f)
                lineToRelative(-2.35f, -7.59f)
                lineTo(22f, 10f)
                close()
            }
        }.build()
        return _StarRate!!
    }

@Suppress("ObjectPropertyName")
private var _StarRate: ImageVector? = null
