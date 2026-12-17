package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.EvStation: ImageVector
    get() {
        if (_EvStation != null) {
            return _EvStation!!
        }
        _EvStation = ImageVector.Builder(
            name = "EvStation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 408f)
                lineTo(489f, 408f)
                lineTo(489f, 180f)
                lineTo(220f, 180f)
                lineTo(220f, 408f)
                close()
                moveTo(220f, 780f)
                lineTo(489f, 780f)
                lineTo(489f, 468f)
                lineTo(220f, 468f)
                lineTo(220f, 780f)
                close()
                moveTo(160f, 840f)
                lineTo(160f, 120f)
                lineTo(549f, 120f)
                lineTo(549f, 468f)
                lineTo(664f, 468f)
                lineTo(664f, 788f)
                lineTo(785f, 788f)
                lineTo(785f, 350f)
                lineTo(740f, 350f)
                lineTo(740f, 230f)
                lineTo(760f, 230f)
                lineTo(760f, 180f)
                lineTo(790f, 180f)
                lineTo(790f, 230f)
                lineTo(830f, 230f)
                lineTo(830f, 180f)
                lineTo(860f, 180f)
                lineTo(860f, 230f)
                lineTo(880f, 230f)
                lineTo(880f, 350f)
                lineTo(835f, 350f)
                lineTo(835f, 840f)
                lineTo(614f, 840f)
                lineTo(614f, 518f)
                lineTo(549f, 518f)
                lineTo(549f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(489f, 780f)
                lineTo(220f, 780f)
                lineTo(489f, 780f)
                close()
                moveTo(337f, 746f)
                lineTo(425f, 606f)
                lineTo(372f, 606f)
                lineTo(372f, 501f)
                lineTo(285f, 641f)
                lineTo(337f, 641f)
                lineTo(337f, 746f)
                close()
            }
        }.build()
        return _EvStation!!
    }

@Suppress("ObjectPropertyName")
private var _EvStation: ImageVector? = null
