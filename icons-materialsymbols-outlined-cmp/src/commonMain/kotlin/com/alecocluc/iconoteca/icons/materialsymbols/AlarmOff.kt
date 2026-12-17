package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.AlarmOff: ImageVector
    get() {
        if (_AlarmOff != null) {
            return _AlarmOff!!
        }
        _AlarmOff = ImageVector.Builder(
            name = "AlarmOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(783f, 700f)
                lineTo(738f, 655f)
                quadTo(755f, 624f, 763f, 589.5f)
                quadTo(771f, 555f, 771f, 519f)
                quadTo(773f, 391f, 682f, 306f)
                quadTo(591f, 221f, 466f, 221f)
                quadTo(432f, 221f, 398.5f, 229f)
                quadTo(365f, 237f, 336f, 253f)
                lineTo(292f, 209f)
                quadTo(333f, 184f, 376f, 172.5f)
                quadTo(419f, 161f, 466f, 161f)
                quadTo(541f, 161f, 607.5f, 188.5f)
                quadTo(674f, 216f, 724f, 264f)
                quadTo(774f, 312f, 803f, 377.5f)
                quadTo(832f, 443f, 831f, 519f)
                quadTo(830f, 566f, 818f, 612f)
                quadTo(806f, 658f, 783f, 700f)
                close()
                moveTo(853f, 298f)
                lineTo(689f, 133f)
                lineTo(734f, 94f)
                lineTo(899f, 252f)
                lineTo(853f, 298f)
                close()
                moveTo(841f, 928f)
                lineTo(708f, 795f)
                quadTo(663f, 835f, 601f, 857.5f)
                quadTo(539f, 880f, 472f, 880f)
                quadTo(398f, 880f, 333f, 852f)
                quadTo(268f, 824f, 220f, 775f)
                quadTo(172f, 726f, 144f, 660f)
                quadTo(116f, 594f, 116f, 518f)
                quadTo(116f, 454f, 137f, 397f)
                quadTo(158f, 340f, 202f, 286f)
                lineTo(150f, 234f)
                lineTo(91f, 293f)
                lineTo(46f, 248f)
                lineTo(105f, 189f)
                lineTo(35f, 119f)
                lineTo(78f, 76f)
                lineTo(884f, 885f)
                lineTo(841f, 928f)
                close()
                moveTo(472f, 818f)
                quadTo(524f, 817f, 573f, 799.5f)
                quadTo(622f, 782f, 663f, 749f)
                lineTo(242f, 328f)
                quadTo(208f, 369f, 190.5f, 417.5f)
                quadTo(173f, 466f, 173f, 519f)
                quadTo(173f, 644f, 259f, 732f)
                quadTo(345f, 820f, 472f, 818f)
                close()
                moveTo(453f, 538f)
                close()
                moveTo(537f, 454f)
                close()
            }
        }.build()
        return _AlarmOff!!
    }

@Suppress("ObjectPropertyName")
private var _AlarmOff: ImageVector? = null
