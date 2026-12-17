package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.HelpCenter: ImageVector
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
                moveTo(504f, 703f)
                quadTo(515f, 692f, 515f, 676f)
                quadTo(515f, 660f, 504f, 649f)
                quadTo(493f, 638f, 477f, 638f)
                quadTo(461f, 638f, 450f, 649f)
                quadTo(439f, 660f, 439f, 676f)
                quadTo(439f, 692f, 450f, 703f)
                quadTo(461f, 714f, 477f, 714f)
                quadTo(493f, 714f, 504f, 703f)
                close()
                moveTo(605f, 359f)
                quadTo(605f, 306f, 571f, 275f)
                quadTo(537f, 244f, 479f, 244f)
                quadTo(437f, 244f, 403.5f, 261.5f)
                quadTo(370f, 279f, 350f, 312f)
                quadTo(344f, 321f, 349f, 331.5f)
                quadTo(354f, 342f, 365f, 347f)
                quadTo(376f, 352f, 386.5f, 348.5f)
                quadTo(397f, 345f, 405f, 336f)
                quadTo(419f, 319f, 437.5f, 310f)
                quadTo(456f, 301f, 479f, 301f)
                quadTo(511f, 301f, 529.5f, 317f)
                quadTo(548f, 333f, 548f, 361f)
                quadTo(548f, 381f, 537f, 399.5f)
                quadTo(526f, 418f, 500f, 443f)
                quadTo(472f, 469f, 460f, 490f)
                quadTo(448f, 511f, 445f, 538f)
                quadTo(444f, 549f, 452.5f, 557.5f)
                quadTo(461f, 566f, 473f, 566f)
                quadTo(484f, 566f, 492.5f, 558f)
                quadTo(501f, 550f, 503f, 538f)
                quadTo(507f, 521f, 516.5f, 506f)
                quadTo(526f, 491f, 546f, 471f)
                quadTo(578f, 439f, 591.5f, 413.5f)
                quadTo(605f, 388f, 605f, 359f)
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
            }
        }.build()
        return _HelpCenter!!
    }

@Suppress("ObjectPropertyName")
private var _HelpCenter: ImageVector? = null
