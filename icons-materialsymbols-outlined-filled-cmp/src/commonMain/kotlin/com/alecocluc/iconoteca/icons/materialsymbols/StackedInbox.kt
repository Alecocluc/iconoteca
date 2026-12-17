package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.StackedInbox: ImageVector
    get() {
        if (_StackedInbox != null) {
            return _StackedInbox!!
        }
        _StackedInbox = ImageVector.Builder(
            name = "StackedInbox",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210f, 720f)
                quadTo(187f, 720f, 168.5f, 701.5f)
                quadTo(150f, 683f, 150f, 660f)
                lineTo(150f, 180f)
                quadTo(150f, 156f, 168.5f, 138f)
                quadTo(187f, 120f, 210f, 120f)
                lineTo(870f, 120f)
                quadTo(894f, 120f, 912f, 138f)
                quadTo(930f, 156f, 930f, 180f)
                lineTo(930f, 660f)
                quadTo(930f, 683f, 912f, 701.5f)
                quadTo(894f, 720f, 870f, 720f)
                lineTo(210f, 720f)
                close()
                moveTo(540.5f, 544f)
                quadTo(578f, 544f, 607f, 514f)
                quadTo(636f, 484f, 636f, 446f)
                lineTo(870f, 446f)
                lineTo(870f, 180f)
                lineTo(210f, 180f)
                lineTo(210f, 446f)
                lineTo(444f, 446f)
                quadTo(444f, 484f, 473.5f, 514f)
                quadTo(503f, 544f, 540.5f, 544f)
                close()
                moveTo(739f, 840f)
                lineTo(90f, 840f)
                quadTo(67f, 840f, 48.5f, 821.5f)
                quadTo(30f, 803f, 30f, 780f)
                lineTo(30f, 311f)
                lineTo(90f, 311f)
                lineTo(90f, 780f)
                lineTo(739f, 780f)
                lineTo(739f, 840f)
                close()
            }
        }.build()
        return _StackedInbox!!
    }

@Suppress("ObjectPropertyName")
private var _StackedInbox: ImageVector? = null
