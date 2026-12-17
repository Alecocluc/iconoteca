package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.ChevronRight: ImageVector
    get() {
        if (_ChevronRight != null) {
            return _ChevronRight!!
        }
        _ChevronRight = ImageVector.Builder(
            name = "ChevronRight",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.14601f, 3.14579f)
                curveTo(5.95101f, 3.34079f, 5.95101f, 3.65779f, 6.14601f, 3.85279f)
                lineTo(10.292f, 7.99879f)
                lineTo(6.14601f, 12.1448f)
                curveTo(5.95101f, 12.3398f, 5.95101f, 12.6568f, 6.14601f, 12.8518f)
                curveTo(6.34101f, 13.0468f, 6.65801f, 13.0468f, 6.85301f, 12.8518f)
                lineTo(11.353f, 8.35179f)
                curveTo(11.548f, 8.15679f, 11.548f, 7.83979f, 11.353f, 7.64478f)
                lineTo(6.85301f, 3.14479f)
                curveTo(6.65801f, 2.94979f, 6.34101f, 2.95079f, 6.14601f, 3.14579f)
                close()
            }
        }.build()
        return _ChevronRight!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronRight: ImageVector? = null
