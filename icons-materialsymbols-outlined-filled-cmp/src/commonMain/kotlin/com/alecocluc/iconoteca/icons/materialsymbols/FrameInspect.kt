package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FrameInspect: ImageVector
    get() {
        if (_FrameInspect != null) {
            return _FrameInspect!!
        }
        _FrameInspect = ImageVector.Builder(
            name = "FrameInspect",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(521f, 521.16f)
                quadTo(550f, 492.31f, 550f, 450.16f)
                quadTo(550f, 408f, 521.16f, 379f)
                quadTo(492.31f, 350f, 450.16f, 350f)
                quadTo(408f, 350f, 379f, 378.84f)
                quadTo(350f, 407.69f, 350f, 449.84f)
                quadTo(350f, 492f, 378.84f, 521f)
                quadTo(407.69f, 550f, 449.84f, 550f)
                quadTo(492f, 550f, 521f, 521.16f)
                close()
                moveTo(643f, 686f)
                lineTo(539f, 582f)
                quadTo(517f, 596f, 494.5f, 603f)
                quadTo(472f, 610f, 450.47f, 610f)
                quadTo(384f, 610f, 337f, 563f)
                quadTo(290f, 516f, 290f, 450f)
                quadTo(290f, 384f, 337f, 337f)
                quadTo(384f, 290f, 450f, 290f)
                quadTo(516f, 290f, 563f, 337f)
                quadTo(610f, 384f, 610f, 450.47f)
                quadTo(610f, 472f, 602.5f, 494.5f)
                quadTo(595f, 517f, 581f, 539f)
                lineTo(686f, 644f)
                lineTo(643f, 686f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 608f)
                lineTo(180f, 608f)
                lineTo(180f, 780f)
                lineTo(352f, 780f)
                lineTo(352f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(608f, 840f)
                lineTo(608f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 608f)
                lineTo(840f, 608f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(608f, 840f)
                close()
                moveTo(120f, 352f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(352f, 120f)
                lineTo(352f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 352f)
                lineTo(120f, 352f)
                close()
                moveTo(780f, 352f)
                lineTo(780f, 180f)
                lineTo(608f, 180f)
                lineTo(608f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 352f)
                lineTo(780f, 352f)
                close()
            }
        }.build()
        return _FrameInspect!!
    }

@Suppress("ObjectPropertyName")
private var _FrameInspect: ImageVector? = null
