package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.NetworkWifi2Bar: ImageVector
    get() {
        if (_NetworkWifi2Bar != null) {
            return _NetworkWifi2Bar!!
        }
        _NetworkWifi2Bar = ImageVector.Builder(
            name = "NetworkWifi2Bar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(438f, 798f)
                lineTo(47f, 407f)
                quadTo(38f, 398f, 33.5f, 386.5f)
                quadTo(29f, 375f, 29f, 364f)
                quadTo(29f, 351f, 34.5f, 339f)
                quadTo(40f, 327f, 51f, 318f)
                quadTo(142f, 242f, 251.5f, 201f)
                quadTo(361f, 160f, 480f, 160f)
                quadTo(599f, 160f, 708.5f, 201f)
                quadTo(818f, 242f, 909f, 318f)
                quadTo(920f, 327f, 925.5f, 339f)
                quadTo(931f, 351f, 931f, 364f)
                quadTo(931f, 375f, 926.5f, 386.5f)
                quadTo(922f, 398f, 913f, 407f)
                lineTo(522f, 798f)
                quadTo(513f, 807f, 502f, 811f)
                quadTo(491f, 815f, 480f, 815f)
                quadTo(469f, 815f, 458f, 811f)
                quadTo(447f, 807f, 438f, 798f)
                close()
                moveTo(273f, 551f)
                quadTo(318f, 516f, 369.5f, 496f)
                quadTo(421f, 476f, 480f, 476f)
                quadTo(539f, 476f, 590.5f, 496f)
                quadTo(642f, 516f, 687f, 551f)
                lineTo(872f, 366f)
                quadTo(785f, 298f, 687.5f, 259f)
                quadTo(590f, 220f, 480f, 220f)
                quadTo(370f, 220f, 272.5f, 259f)
                quadTo(175f, 298f, 88f, 366f)
                lineTo(273f, 551f)
                close()
            }
        }.build()
        return _NetworkWifi2Bar!!
    }

@Suppress("ObjectPropertyName")
private var _NetworkWifi2Bar: ImageVector? = null
