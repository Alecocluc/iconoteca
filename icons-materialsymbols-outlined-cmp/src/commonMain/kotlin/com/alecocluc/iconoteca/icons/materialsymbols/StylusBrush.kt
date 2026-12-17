package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.StylusBrush: ImageVector
    get() {
        if (_StylusBrush != null) {
            return _StylusBrush!!
        }
        _StylusBrush = ImageVector.Builder(
            name = "StylusBrush",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 634f)
                quadTo(380f, 634f, 310f, 563.5f)
                quadTo(240f, 493f, 240f, 394f)
                quadTo(240f, 346f, 257f, 300f)
                quadTo(274f, 254f, 307.5f, 210f)
                quadTo(341f, 166f, 392f, 123.5f)
                quadTo(443f, 81f, 511f, 40f)
                quadTo(514f, 87f, 541.5f, 131f)
                quadTo(569f, 175f, 617f, 213f)
                quadTo(668f, 254f, 694f, 299.5f)
                quadTo(720f, 345f, 720f, 394f)
                quadTo(720f, 493f, 650f, 563.5f)
                quadTo(580f, 634f, 480f, 634f)
                close()
                moveTo(607.5f, 521f)
                quadTo(660f, 468f, 660f, 394f)
                quadTo(660f, 359f, 640f, 325.5f)
                quadTo(620f, 292f, 579f, 260f)
                quadTo(547f, 235f, 520.5f, 204f)
                quadTo(494f, 173f, 474f, 136f)
                quadTo(381f, 210f, 340.5f, 270.5f)
                quadTo(300f, 331f, 300f, 394f)
                quadTo(300f, 468f, 352.5f, 521f)
                quadTo(405f, 574f, 480f, 574f)
                quadTo(555f, 574f, 607.5f, 521f)
                close()
                moveTo(480f, 355f)
                close()
                moveTo(160f, 840f)
                lineTo(181f, 783f)
                quadTo(189f, 761f, 208f, 747.5f)
                quadTo(227f, 734f, 250f, 734f)
                lineTo(710f, 734f)
                quadTo(733f, 734f, 752f, 747.5f)
                quadTo(771f, 761f, 779f, 783f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
            }
        }.build()
        return _StylusBrush!!
    }

@Suppress("ObjectPropertyName")
private var _StylusBrush: ImageVector? = null
