package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TabletMac: ImageVector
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
                moveTo(511.5f, 836.32f)
                quadTo(520f, 827.65f, 520f, 814.82f)
                quadTo(520f, 802f, 511.32f, 793.5f)
                quadTo(502.65f, 785f, 489.82f, 785f)
                quadTo(477f, 785f, 468.5f, 793.68f)
                quadTo(460f, 802.35f, 460f, 815.18f)
                quadTo(460f, 828f, 468.68f, 836.5f)
                quadTo(477.35f, 845f, 490.18f, 845f)
                quadTo(503f, 845f, 511.5f, 836.32f)
                close()
                moveTo(180f, 920f)
                quadTo(155.25f, 920f, 137.63f, 902.37f)
                quadTo(120f, 884.75f, 120f, 860f)
                lineTo(120f, 100f)
                quadTo(120f, 75.25f, 137.63f, 57.62f)
                quadTo(155.25f, 40f, 180f, 40f)
                lineTo(780f, 40f)
                quadTo(804.75f, 40f, 822.38f, 57.62f)
                quadTo(840f, 75.25f, 840f, 100f)
                lineTo(840f, 860f)
                quadTo(840f, 884.75f, 822.38f, 902.37f)
                quadTo(804.75f, 920f, 780f, 920f)
                lineTo(180f, 920f)
                close()
                moveTo(180f, 710f)
                lineTo(780f, 710f)
                lineTo(780f, 190f)
                lineTo(180f, 190f)
                lineTo(180f, 710f)
                close()
            }
        }.build()
        return _TabletMac!!
    }

@Suppress("ObjectPropertyName")
private var _TabletMac: ImageVector? = null
