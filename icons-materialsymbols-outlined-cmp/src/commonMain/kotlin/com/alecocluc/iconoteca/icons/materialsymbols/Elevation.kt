package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Elevation: ImageVector
    get() {
        if (_Elevation != null) {
            return _Elevation!!
        }
        _Elevation = ImageVector.Builder(
            name = "Elevation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(82f, 840f)
                lineTo(340f, 480f)
                lineTo(542f, 480f)
                lineTo(840f, 132f)
                lineTo(840f, 840f)
                lineTo(82f, 840f)
                close()
                moveTo(144f, 583f)
                lineTo(96f, 548f)
                lineTo(259f, 320f)
                lineTo(460f, 320f)
                lineTo(645f, 105f)
                lineTo(690f, 144f)
                lineTo(488f, 380f)
                lineTo(289f, 380f)
                lineTo(144f, 583f)
                close()
                moveTo(199f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 294f)
                lineTo(569f, 540f)
                lineTo(370f, 540f)
                lineTo(199f, 780f)
                close()
                moveTo(780f, 780f)
                close()
            }
        }.build()
        return _Elevation!!
    }

@Suppress("ObjectPropertyName")
private var _Elevation: ImageVector? = null
