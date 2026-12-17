package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.KeyboardCapslockBadge: ImageVector
    get() {
        if (_KeyboardCapslockBadge != null) {
            return _KeyboardCapslockBadge!!
        }
        _KeyboardCapslockBadge = ImageVector.Builder(
            name = "KeyboardCapslockBadge",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(324f, 670f)
                lineTo(636f, 670f)
                quadTo(648.75f, 670f, 657.38f, 661.32f)
                quadTo(666f, 652.65f, 666f, 639.82f)
                quadTo(666f, 627f, 657.38f, 618.5f)
                quadTo(648.75f, 610f, 636f, 610f)
                lineTo(324f, 610f)
                quadTo(311.25f, 610f, 302.63f, 618.68f)
                quadTo(294f, 627.35f, 294f, 640.18f)
                quadTo(294f, 653f, 302.63f, 661.5f)
                quadTo(311.25f, 670f, 324f, 670f)
                close()
                moveTo(480f, 362f)
                lineTo(603f, 485f)
                quadTo(612f, 494f, 624f, 494f)
                quadTo(636f, 494f, 645f, 485f)
                quadTo(654f, 476f, 654f, 464f)
                quadTo(654f, 452f, 645f, 443f)
                lineTo(501f, 299f)
                quadTo(492f, 290f, 480f, 290f)
                quadTo(468f, 290f, 459f, 299f)
                lineTo(315f, 443f)
                quadTo(306f, 452f, 306f, 464f)
                quadTo(306f, 476f, 315f, 485f)
                quadTo(324f, 494f, 336f, 494f)
                quadTo(348f, 494f, 357f, 485f)
                lineTo(480f, 362f)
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
        return _KeyboardCapslockBadge!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardCapslockBadge: ImageVector? = null
