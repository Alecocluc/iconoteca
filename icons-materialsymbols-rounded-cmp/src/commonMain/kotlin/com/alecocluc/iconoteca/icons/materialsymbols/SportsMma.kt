package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SportsMma: ImageVector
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
                moveTo(320f, 840f)
                quadTo(302f, 840f, 291f, 829f)
                quadTo(280f, 818f, 280f, 800f)
                lineTo(280f, 705f)
                lineTo(680f, 705f)
                lineTo(680f, 800f)
                quadTo(680f, 818f, 669f, 829f)
                quadTo(658f, 840f, 640f, 840f)
                lineTo(320f, 840f)
                close()
                moveTo(760f, 315f)
                lineTo(760f, 442f)
                quadTo(760f, 449f, 759f, 451f)
                lineTo(728f, 599f)
                quadTo(724f, 616f, 712f, 626f)
                quadTo(700f, 636f, 683f, 636f)
                lineTo(277f, 636f)
                quadTo(260f, 636f, 248f, 626f)
                quadTo(236f, 616f, 232f, 599f)
                lineTo(201f, 451f)
                quadTo(200f, 449f, 200f, 442f)
                lineTo(200f, 180f)
                quadTo(200f, 154f, 217f, 137f)
                quadTo(234f, 120f, 260f, 120f)
                lineTo(630f, 120f)
                quadTo(656f, 120f, 673f, 137f)
                quadTo(690f, 154f, 690f, 180f)
                lineTo(690f, 315f)
                quadTo(690f, 299f, 699.5f, 289.5f)
                quadTo(709f, 280f, 725f, 280f)
                quadTo(741f, 280f, 750.5f, 289.5f)
                quadTo(760f, 299f, 760f, 315f)
                close()
                moveTo(289f, 576f)
                lineTo(671f, 576f)
                lineTo(700f, 429f)
                lineTo(700f, 392f)
                lineTo(630f, 392f)
                lineTo(630f, 180f)
                lineTo(260f, 180f)
                lineTo(260f, 429f)
                lineTo(289f, 576f)
                close()
                moveTo(480f, 378f)
                close()
                moveTo(402f, 392f)
                lineTo(488f, 392f)
                quadTo(516f, 392f, 535.5f, 372.5f)
                quadTo(555f, 353f, 555f, 325f)
                quadTo(555f, 297f, 535.5f, 277.5f)
                quadTo(516f, 258f, 488f, 258f)
                lineTo(402f, 258f)
                quadTo(374f, 258f, 354.5f, 277.5f)
                quadTo(335f, 297f, 335f, 325f)
                quadTo(335f, 353f, 354.5f, 372.5f)
                quadTo(374f, 392f, 402f, 392f)
                close()
            }
        }.build()
        return _SportsMma!!
    }

@Suppress("ObjectPropertyName")
private var _SportsMma: ImageVector? = null
