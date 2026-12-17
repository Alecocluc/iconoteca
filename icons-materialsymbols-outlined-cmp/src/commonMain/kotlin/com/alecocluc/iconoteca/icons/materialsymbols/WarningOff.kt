package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.WarningOff: ImageVector
    get() {
        if (_WarningOff != null) {
            return _WarningOff!!
        }
        _WarningOff = ImageVector.Builder(
            name = "WarningOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(462.5f, 714.5f)
                quadTo(454f, 706f, 454f, 693f)
                quadTo(454f, 680f, 462.5f, 671.5f)
                quadTo(471f, 663f, 484f, 663f)
                quadTo(497f, 663f, 505.5f, 671.5f)
                quadTo(514f, 680f, 514f, 693f)
                quadTo(514f, 706f, 505.5f, 714.5f)
                quadTo(497f, 723f, 484f, 723f)
                quadTo(471f, 723f, 462.5f, 714.5f)
                close()
                moveTo(454f, 612f)
                lineTo(454f, 454f)
                lineTo(514f, 514f)
                lineTo(514f, 612f)
                lineTo(454f, 612f)
                close()
                moveTo(913f, 828f)
                lineTo(749f, 664f)
                lineTo(480f, 200f)
                lineTo(408f, 323f)
                lineTo(365f, 279f)
                lineTo(480f, 80f)
                lineTo(913f, 828f)
                close()
                moveTo(144f, 780f)
                lineTo(694f, 780f)
                lineTo(346f, 432f)
                lineTo(144f, 780f)
                close()
                moveTo(837f, 923f)
                lineTo(754f, 840f)
                lineTo(40f, 840f)
                lineTo(302f, 388f)
                lineTo(37f, 123f)
                lineTo(80f, 80f)
                lineTo(880f, 880f)
                lineTo(837f, 923f)
                close()
                moveTo(520f, 606f)
                close()
                moveTo(578f, 493f)
                close()
            }
        }.build()
        return _WarningOff!!
    }

@Suppress("ObjectPropertyName")
private var _WarningOff: ImageVector? = null
