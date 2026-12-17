package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Ballot: ImageVector
    get() {
        if (_Ballot != null) {
            return _Ballot!!
        }
        _Ballot = ImageVector.Builder(
            name = "Ballot",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(453f, 395f)
                lineTo(681f, 395f)
                lineTo(681f, 335f)
                lineTo(453f, 335f)
                lineTo(453f, 395f)
                close()
                moveTo(453f, 625f)
                lineTo(681f, 625f)
                lineTo(681f, 565f)
                lineTo(453f, 565f)
                lineTo(453f, 625f)
                close()
                moveTo(384.5f, 401.5f)
                quadTo(400f, 386f, 400f, 365f)
                quadTo(400f, 344f, 384.5f, 328.5f)
                quadTo(369f, 313f, 348f, 313f)
                quadTo(327f, 313f, 311.5f, 328.5f)
                quadTo(296f, 344f, 296f, 365f)
                quadTo(296f, 386f, 311.5f, 401.5f)
                quadTo(327f, 417f, 348f, 417f)
                quadTo(369f, 417f, 384.5f, 401.5f)
                close()
                moveTo(384.5f, 631.5f)
                quadTo(400f, 616f, 400f, 595f)
                quadTo(400f, 574f, 384.5f, 558.5f)
                quadTo(369f, 543f, 348f, 543f)
                quadTo(327f, 543f, 311.5f, 558.5f)
                quadTo(296f, 574f, 296f, 595f)
                quadTo(296f, 616f, 311.5f, 631.5f)
                quadTo(327f, 647f, 348f, 647f)
                quadTo(369f, 647f, 384.5f, 631.5f)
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
        return _Ballot!!
    }

@Suppress("ObjectPropertyName")
private var _Ballot: ImageVector? = null
