package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.PlaceItem: ImageVector
    get() {
        if (_PlaceItem != null) {
            return _PlaceItem!!
        }
        _PlaceItem = ImageVector.Builder(
            name = "PlaceItem",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 280f)
                lineTo(390f, 280f)
                lineTo(390f, 340f)
                lineTo(180f, 340f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 340f)
                lineTo(570f, 340f)
                lineTo(570f, 280f)
                lineTo(840f, 280f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(480f, 637f)
                lineTo(318f, 475f)
                lineTo(361f, 432f)
                lineTo(450f, 521f)
                lineTo(450f, 0f)
                lineTo(510f, 0f)
                lineTo(510f, 521f)
                lineTo(599f, 432f)
                lineTo(642f, 475f)
                lineTo(480f, 637f)
                close()
            }
        }.build()
        return _PlaceItem!!
    }

@Suppress("ObjectPropertyName")
private var _PlaceItem: ImageVector? = null
