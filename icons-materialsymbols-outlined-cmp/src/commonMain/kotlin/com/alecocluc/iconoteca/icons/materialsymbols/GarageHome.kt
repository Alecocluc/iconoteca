package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.GarageHome: ImageVector
    get() {
        if (_GarageHome != null) {
            return _GarageHome!!
        }
        _GarageHome = ImageVector.Builder(
            name = "GarageHome",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 840f)
                lineTo(160f, 360f)
                lineTo(480f, 120f)
                lineTo(800f, 360f)
                lineTo(800f, 840f)
                lineTo(740f, 840f)
                lineTo(740f, 390f)
                lineTo(480f, 195f)
                lineTo(220f, 390f)
                lineTo(220f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(340f, 780f)
                lineTo(620f, 780f)
                lineTo(620f, 670f)
                lineTo(340f, 670f)
                lineTo(340f, 780f)
                close()
                moveTo(340f, 610f)
                lineTo(620f, 610f)
                lineTo(620f, 500f)
                lineTo(340f, 500f)
                lineTo(340f, 610f)
                close()
                moveTo(280f, 840f)
                lineTo(280f, 440f)
                lineTo(680f, 440f)
                lineTo(680f, 840f)
                lineTo(280f, 840f)
                close()
            }
        }.build()
        return _GarageHome!!
    }

@Suppress("ObjectPropertyName")
private var _GarageHome: ImageVector? = null
