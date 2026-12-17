package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SportsMma: ImageVector
    get() {
        if (_SportsMma != null) {
            return _SportsMma!!
        }
        _SportsMma = ImageVector.Builder(
            name = "SportsMma",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 840f)
                lineTo(280f, 705f)
                lineTo(680f, 705f)
                lineTo(680f, 840f)
                lineTo(280f, 840f)
                close()
                moveTo(240f, 636f)
                lineTo(200f, 446f)
                lineTo(200f, 120f)
                lineTo(690f, 120f)
                lineTo(690f, 280f)
                lineTo(760f, 280f)
                lineTo(760f, 446f)
                lineTo(720f, 636f)
                lineTo(240f, 636f)
                close()
                moveTo(288.57f, 576f)
                lineTo(671f, 576f)
                lineTo(700f, 429f)
                lineTo(700f, 392f)
                lineTo(630f, 392f)
                lineTo(630f, 180f)
                lineTo(260f, 180f)
                lineTo(260f, 429f)
                lineTo(288.57f, 576f)
                close()
                moveTo(335f, 392f)
                lineTo(555f, 392f)
                lineTo(555f, 258f)
                lineTo(335f, 258f)
                lineTo(335f, 392f)
                close()
                moveTo(480f, 378f)
                close()
            }
        }.build()
        return _SportsMma!!
    }

@Suppress("ObjectPropertyName")
private var _SportsMma: ImageVector? = null
