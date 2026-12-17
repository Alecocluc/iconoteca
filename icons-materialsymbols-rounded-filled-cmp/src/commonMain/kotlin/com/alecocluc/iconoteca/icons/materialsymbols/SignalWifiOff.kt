package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SignalWifiOff: ImageVector
    get() {
        if (_SignalWifiOff != null) {
            return _SignalWifiOff!!
        }
        _SignalWifiOff = ImageVector.Builder(
            name = "SignalWifiOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(703f, 605f)
                quadTo(697f, 605f, 692f, 603f)
                quadTo(687f, 601f, 682f, 596f)
                lineTo(308f, 223f)
                quadTo(304f, 219f, 302.5f, 214.5f)
                quadTo(301f, 210f, 301f, 205f)
                quadTo(301f, 197f, 306f, 189.5f)
                quadTo(311f, 182f, 320f, 180f)
                quadTo(359f, 170f, 399f, 165f)
                quadTo(439f, 160f, 480f, 160f)
                quadTo(607f, 160f, 722.5f, 208.5f)
                quadTo(838f, 257f, 935f, 339f)
                quadTo(940f, 344f, 942.5f, 349.5f)
                quadTo(945f, 355f, 945f, 362f)
                quadTo(945f, 368f, 943.5f, 373f)
                quadTo(942f, 378f, 937f, 383f)
                lineTo(724f, 596f)
                quadTo(719f, 601f, 714f, 603f)
                quadTo(709f, 605f, 703f, 605f)
                close()
                moveTo(816f, 901f)
                lineTo(617f, 703f)
                lineTo(501f, 819f)
                quadTo(492f, 828f, 480f, 828f)
                quadTo(468f, 828f, 459f, 819f)
                lineTo(23f, 383f)
                quadTo(14f, 374f, 14.5f, 361f)
                quadTo(15f, 348f, 25f, 339f)
                quadTo(57f, 310f, 89.5f, 287f)
                quadTo(122f, 264f, 158f, 244f)
                lineTo(58f, 144f)
                quadTo(49f, 135f, 49f, 122.5f)
                quadTo(49f, 110f, 58f, 101f)
                quadTo(67f, 92f, 79.5f, 92f)
                quadTo(92f, 92f, 101f, 101f)
                lineTo(859f, 859f)
                quadTo(868f, 868f, 868f, 880f)
                quadTo(868f, 892f, 859f, 901f)
                quadTo(850f, 910f, 837.5f, 910f)
                quadTo(825f, 910f, 816f, 901f)
                close()
            }
        }.build()
        return _SignalWifiOff!!
    }

@Suppress("ObjectPropertyName")
private var _SignalWifiOff: ImageVector? = null
