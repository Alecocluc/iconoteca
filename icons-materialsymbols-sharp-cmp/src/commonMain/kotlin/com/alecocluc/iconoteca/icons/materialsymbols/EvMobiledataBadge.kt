package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.EvMobiledataBadge: ImageVector
    get() {
        if (_EvMobiledataBadge != null) {
            return _EvMobiledataBadge!!
        }
        _EvMobiledataBadge = ImageVector.Builder(
            name = "EvMobiledataBadge",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 680f)
                lineTo(440f, 680f)
                lineTo(440f, 620f)
                lineTo(260f, 620f)
                lineTo(260f, 510f)
                lineTo(400f, 510f)
                lineTo(400f, 450f)
                lineTo(260f, 450f)
                lineTo(260f, 340f)
                lineTo(440f, 340f)
                lineTo(440f, 280f)
                lineTo(200f, 280f)
                lineTo(200f, 680f)
                close()
                moveTo(585f, 680f)
                lineTo(655f, 680f)
                lineTo(760f, 280f)
                lineTo(698f, 280f)
                lineTo(620f, 583f)
                lineTo(542f, 280f)
                lineTo(480f, 280f)
                lineTo(585f, 680f)
                close()
                moveTo(40f, 840f)
                lineTo(40f, 120f)
                lineTo(920f, 120f)
                lineTo(920f, 840f)
                lineTo(40f, 840f)
                close()
                moveTo(100f, 780f)
                lineTo(860f, 780f)
                lineTo(860f, 180f)
                lineTo(100f, 180f)
                lineTo(100f, 780f)
                close()
                moveTo(100f, 780f)
                lineTo(100f, 180f)
                lineTo(100f, 780f)
                close()
            }
        }.build()
        return _EvMobiledataBadge!!
    }

@Suppress("ObjectPropertyName")
private var _EvMobiledataBadge: ImageVector? = null
