package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.TabletMac: ImageVector
    get() {
        if (_TabletMac != null) {
            return _TabletMac!!
        }
        _TabletMac = ImageVector.Builder(
            name = "TabletMac",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 920f)
                lineTo(120f, 40f)
                lineTo(840f, 40f)
                lineTo(840f, 920f)
                lineTo(120f, 920f)
                close()
                moveTo(180f, 770f)
                lineTo(180f, 860f)
                lineTo(780f, 860f)
                lineTo(780f, 770f)
                lineTo(180f, 770f)
                close()
                moveTo(180f, 710f)
                lineTo(780f, 710f)
                lineTo(780f, 190f)
                lineTo(180f, 190f)
                lineTo(180f, 710f)
                close()
                moveTo(180f, 130f)
                lineTo(780f, 130f)
                lineTo(780f, 100f)
                lineTo(180f, 100f)
                lineTo(180f, 130f)
                close()
                moveTo(180f, 130f)
                lineTo(180f, 100f)
                lineTo(180f, 130f)
                close()
                moveTo(180f, 770f)
                lineTo(180f, 860f)
                lineTo(180f, 770f)
                close()
                moveTo(501.5f, 836.32f)
                quadTo(510f, 827.65f, 510f, 814.82f)
                quadTo(510f, 802f, 501.32f, 793.5f)
                quadTo(492.65f, 785f, 479.82f, 785f)
                quadTo(467f, 785f, 458.5f, 793.68f)
                quadTo(450f, 802.35f, 450f, 815.18f)
                quadTo(450f, 828f, 458.68f, 836.5f)
                quadTo(467.35f, 845f, 480.18f, 845f)
                quadTo(493f, 845f, 501.5f, 836.32f)
                close()
            }
        }.build()
        return _TabletMac!!
    }

@Suppress("ObjectPropertyName")
private var _TabletMac: ImageVector? = null
