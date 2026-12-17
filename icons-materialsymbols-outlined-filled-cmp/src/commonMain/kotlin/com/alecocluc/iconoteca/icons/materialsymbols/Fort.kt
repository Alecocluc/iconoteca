package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Fort: ImageVector
    get() {
        if (_Fort != null) {
            return _Fort!!
        }
        _Fort = ImageVector.Builder(
            name = "Fort",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 840f)
                lineTo(40f, 684f)
                lineTo(120f, 604f)
                lineTo(120f, 346f)
                lineTo(40f, 266f)
                lineTo(40f, 120f)
                lineTo(100f, 120f)
                lineTo(100f, 200f)
                lineTo(200f, 200f)
                lineTo(200f, 120f)
                lineTo(260f, 120f)
                lineTo(260f, 200f)
                lineTo(360f, 200f)
                lineTo(360f, 120f)
                lineTo(420f, 120f)
                lineTo(420f, 266f)
                lineTo(340f, 346f)
                lineTo(340f, 420f)
                lineTo(620f, 420f)
                lineTo(620f, 346f)
                lineTo(540f, 266f)
                lineTo(540f, 120f)
                lineTo(600f, 120f)
                lineTo(600f, 200f)
                lineTo(700f, 200f)
                lineTo(700f, 120f)
                lineTo(760f, 120f)
                lineTo(760f, 200f)
                lineTo(860f, 200f)
                lineTo(860f, 120f)
                lineTo(920f, 120f)
                lineTo(920f, 266f)
                lineTo(840f, 346f)
                lineTo(840f, 604f)
                lineTo(920f, 684f)
                lineTo(920f, 840f)
                lineTo(570f, 840f)
                lineTo(570f, 720f)
                quadTo(570f, 682f, 544f, 656f)
                quadTo(518f, 630f, 480f, 630f)
                quadTo(442f, 630f, 416f, 656f)
                quadTo(390f, 682f, 390f, 720f)
                lineTo(390f, 840f)
                lineTo(40f, 840f)
                close()
            }
        }.build()
        return _Fort!!
    }

@Suppress("ObjectPropertyName")
private var _Fort: ImageVector? = null
