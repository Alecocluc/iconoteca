package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.TvGuide: ImageVector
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
                moveTo(320f, 390f)
                lineTo(320f, 610f)
                quadTo(320f, 622.75f, 328.68f, 631.37f)
                quadTo(337.35f, 640f, 350.18f, 640f)
                quadTo(363f, 640f, 371.5f, 631.37f)
                quadTo(380f, 622.75f, 380f, 610f)
                lineTo(380f, 390f)
                lineTo(503f, 390f)
                lineTo(593f, 622f)
                quadTo(595.97f, 630.25f, 603.03f, 635.12f)
                quadTo(610.09f, 640f, 619f, 640f)
                lineTo(640.7f, 640f)
                quadTo(650f, 640f, 657.02f, 635.12f)
                quadTo(664.04f, 630.25f, 667f, 622f)
                lineTo(763f, 374f)
                quadTo(769f, 358f, 759.18f, 344f)
                quadTo(749.36f, 330f, 731.91f, 330f)
                quadTo(721f, 330f, 713.5f, 335.5f)
                quadTo(706f, 341f, 702f, 351f)
                lineTo(630f, 539f)
                lineTo(557f, 349f)
                quadTo(554f, 340f, 546f, 335f)
                quadTo(538f, 330f, 529f, 330f)
                lineTo(210f, 330f)
                quadTo(197.25f, 330f, 188.63f, 338.68f)
                quadTo(180f, 347.35f, 180f, 360.18f)
                quadTo(180f, 373f, 188.63f, 381.5f)
                quadTo(197.25f, 390f, 210f, 390f)
                lineTo(320f, 390f)
                close()
            }
        }.build()
        return _TvGuide!!
    }

@Suppress("ObjectPropertyName")
private var _TvGuide: ImageVector? = null
