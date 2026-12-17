package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ExpansionPanels: ImageVector
    get() {
        if (_ExpansionPanels != null) {
            return _ExpansionPanels!!
        }
        _ExpansionPanels = ImageVector.Builder(
            name = "ExpansionPanels",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 718f)
                lineTo(633f, 565f)
                lineTo(589f, 521f)
                lineTo(480f, 630f)
                lineTo(371f, 521f)
                lineTo(327f, 565f)
                lineTo(480f, 718f)
                close()
                moveTo(371f, 439f)
                lineTo(480f, 330f)
                lineTo(589f, 439f)
                lineTo(633f, 395f)
                lineTo(480f, 242f)
                lineTo(327f, 395f)
                lineTo(371f, 439f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _ExpansionPanels!!
    }

@Suppress("ObjectPropertyName")
private var _ExpansionPanels: ImageVector? = null
