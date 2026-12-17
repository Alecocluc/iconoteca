package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PlaceItem: ImageVector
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
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 340f)
                quadTo(120f, 315.25f, 137.63f, 297.62f)
                quadTo(155.25f, 280f, 180f, 280f)
                lineTo(390f, 280f)
                lineTo(390f, 340f)
                lineTo(180f, 340f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 340f)
                lineTo(570f, 340f)
                lineTo(570f, 280f)
                lineTo(780f, 280f)
                quadTo(804.75f, 280f, 822.38f, 297.62f)
                quadTo(840f, 315.25f, 840f, 340f)
                lineTo(840f, 780f)
                quadTo(840f, 804.75f, 822.38f, 822.37f)
                quadTo(804.75f, 840f, 780f, 840f)
                lineTo(180f, 840f)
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
