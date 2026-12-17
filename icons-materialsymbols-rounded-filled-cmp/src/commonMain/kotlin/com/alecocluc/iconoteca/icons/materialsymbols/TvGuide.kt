package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TvGuide: ImageVector
    get() {
        if (_TvGuide != null) {
            return _TvGuide!!
        }
        _TvGuide = ImageVector.Builder(
            name = "TvGuide",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(320f, 390f)
                lineTo(320f, 610f)
                quadTo(320f, 623f, 328.5f, 631.5f)
                quadTo(337f, 640f, 350f, 640f)
                quadTo(363f, 640f, 371.5f, 631.5f)
                quadTo(380f, 623f, 380f, 610f)
                lineTo(380f, 390f)
                lineTo(503f, 390f)
                lineTo(593f, 622f)
                quadTo(596f, 630f, 603f, 635f)
                quadTo(610f, 640f, 619f, 640f)
                lineTo(641f, 640f)
                quadTo(650f, 640f, 657f, 635f)
                quadTo(664f, 630f, 667f, 622f)
                lineTo(763f, 374f)
                quadTo(769f, 358f, 759f, 344f)
                quadTo(749f, 330f, 732f, 330f)
                quadTo(721f, 330f, 713.5f, 335.5f)
                quadTo(706f, 341f, 702f, 351f)
                lineTo(630f, 539f)
                lineTo(557f, 349f)
                quadTo(554f, 340f, 546f, 335f)
                quadTo(538f, 330f, 529f, 330f)
                lineTo(210f, 330f)
                quadTo(197f, 330f, 188.5f, 338.5f)
                quadTo(180f, 347f, 180f, 360f)
                quadTo(180f, 373f, 188.5f, 381.5f)
                quadTo(197f, 390f, 210f, 390f)
                lineTo(320f, 390f)
                close()
            }
        }.build()
        return _TvGuide!!
    }

@Suppress("ObjectPropertyName")
private var _TvGuide: ImageVector? = null
