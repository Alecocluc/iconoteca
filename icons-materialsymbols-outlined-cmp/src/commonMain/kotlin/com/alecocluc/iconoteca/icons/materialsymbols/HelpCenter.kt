package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.HelpCenter: ImageVector
    get() {
        if (_HelpCenter != null) {
            return _HelpCenter!!
        }
        _HelpCenter = ImageVector.Builder(
            name = "HelpCenter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(504f, 702.97f)
                quadTo(515f, 691.94f, 515f, 675.97f)
                quadTo(515f, 660f, 503.97f, 649f)
                quadTo(492.94f, 638f, 476.97f, 638f)
                quadTo(461f, 638f, 450f, 649.03f)
                quadTo(439f, 660.06f, 439f, 676.03f)
                quadTo(439f, 692f, 450.03f, 703f)
                quadTo(461.06f, 714f, 477.03f, 714f)
                quadTo(493f, 714f, 504f, 702.97f)
                close()
                moveTo(444f, 566f)
                lineTo(501f, 566f)
                quadTo(501f, 535f, 511f, 515.5f)
                quadTo(521f, 496f, 545.72f, 471.28f)
                quadTo(579f, 438f, 592f, 412.5f)
                quadTo(605f, 387f, 605f, 359f)
                quadTo(605f, 306f, 571f, 275f)
                quadTo(537f, 244f, 479.48f, 244f)
                quadTo(427.61f, 244f, 391.31f, 268.5f)
                quadTo(355f, 293f, 338f, 336f)
                lineTo(391f, 358f)
                quadTo(405f, 330f, 427.2f, 315.5f)
                quadTo(449.4f, 301f, 479f, 301f)
                quadTo(511f, 301f, 529.5f, 317f)
                quadTo(548f, 333f, 548f, 361.1f)
                quadTo(548f, 381f, 537f, 399.5f)
                quadTo(526f, 418f, 500f, 443f)
                quadTo(463f, 478f, 453.5f, 503f)
                quadTo(444f, 528f, 444f, 566f)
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
        return _HelpCenter!!
    }

@Suppress("ObjectPropertyName")
private var _HelpCenter: ImageVector? = null
