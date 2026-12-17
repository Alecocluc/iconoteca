package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FanIndirect: ImageVector
    get() {
        if (_FanIndirect != null) {
            return _FanIndirect!!
        }
        _FanIndirect = ImageVector.Builder(
            name = "FanIndirect",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                lineTo(351f, 751f)
                lineTo(394f, 709f)
                lineTo(450f, 765f)
                lineTo(450f, 493f)
                lineTo(510f, 493f)
                lineTo(510f, 765f)
                lineTo(567f, 709f)
                lineTo(609f, 751f)
                lineTo(480f, 880f)
                close()
                moveTo(170f, 734f)
                lineTo(41f, 605f)
                lineTo(170f, 476f)
                lineTo(212f, 518f)
                lineTo(155f, 575f)
                lineTo(284f, 575f)
                lineTo(284f, 340f)
                lineTo(344f, 340f)
                lineTo(344f, 575f)
                quadTo(344f, 599f, 326f, 617f)
                quadTo(308f, 635f, 284f, 635f)
                lineTo(155f, 635f)
                lineTo(212f, 692f)
                lineTo(170f, 734f)
                close()
                moveTo(791f, 734f)
                lineTo(749f, 692f)
                lineTo(806f, 635f)
                lineTo(677f, 635f)
                quadTo(653f, 635f, 635f, 617f)
                quadTo(617f, 599f, 617f, 575f)
                lineTo(617f, 340f)
                lineTo(677f, 340f)
                lineTo(677f, 575f)
                lineTo(806f, 575f)
                lineTo(749f, 518f)
                lineTo(791f, 476f)
                lineTo(920f, 605f)
                lineTo(791f, 734f)
                close()
                moveTo(80f, 452f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 452f)
                lineTo(820f, 392f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 392f)
                lineTo(80f, 452f)
                close()
            }
        }.build()
        return _FanIndirect!!
    }

@Suppress("ObjectPropertyName")
private var _FanIndirect: ImageVector? = null
