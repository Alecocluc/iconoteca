package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PersonPin: ImageVector
    get() {
        if (_PersonPin != null) {
            return _PersonPin!!
        }
        _PersonPin = ImageVector.Builder(
            name = "PersonPin",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(359f, 799f)
                lineTo(180f, 799f)
                quadTo(156f, 799f, 138f, 781f)
                quadTo(120f, 763f, 120f, 739f)
                lineTo(120f, 139f)
                quadTo(120f, 114f, 138f, 96.5f)
                quadTo(156f, 79f, 180f, 79f)
                lineTo(780f, 79f)
                quadTo(804f, 79f, 822f, 96.5f)
                quadTo(840f, 114f, 840f, 139f)
                lineTo(840f, 739f)
                quadTo(840f, 763f, 822f, 781f)
                quadTo(804f, 799f, 780f, 799f)
                lineTo(601f, 799f)
                lineTo(501f, 899f)
                quadTo(496f, 904f, 491f, 906f)
                quadTo(486f, 908f, 480f, 908f)
                quadTo(474f, 908f, 469f, 906f)
                quadTo(464f, 904f, 459f, 899f)
                lineTo(359f, 799f)
                close()
                moveTo(580f, 478f)
                quadTo(620f, 438f, 620f, 380f)
                quadTo(620f, 322f, 580f, 282f)
                quadTo(540f, 242f, 482f, 242f)
                quadTo(424f, 242f, 384f, 282f)
                quadTo(344f, 322f, 344f, 380f)
                quadTo(344f, 438f, 384f, 478f)
                quadTo(424f, 518f, 482f, 518f)
                quadTo(540f, 518f, 580f, 478f)
                close()
                moveTo(180f, 739f)
                lineTo(780f, 739f)
                lineTo(780f, 702f)
                quadTo(720f, 646f, 644f, 611.5f)
                quadTo(568f, 577f, 480f, 577f)
                quadTo(392f, 577f, 316f, 611.5f)
                quadTo(240f, 646f, 180f, 702f)
                lineTo(180f, 739f)
                close()
            }
        }.build()
        return _PersonPin!!
    }

@Suppress("ObjectPropertyName")
private var _PersonPin: ImageVector? = null
