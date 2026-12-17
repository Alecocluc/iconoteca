package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Warning: ImageVector
    get() {
        if (_Warning != null) {
            return _Warning!!
        }
        _Warning = ImageVector.Builder(
            name = "Warning",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 840f)
                lineTo(480f, 80f)
                lineTo(920f, 840f)
                lineTo(40f, 840f)
                close()
                moveTo(144f, 780f)
                lineTo(816f, 780f)
                lineTo(480f, 200f)
                lineTo(144f, 780f)
                close()
                moveTo(505.5f, 714.32f)
                quadTo(514f, 705.65f, 514f, 692.82f)
                quadTo(514f, 680f, 505.32f, 671.5f)
                quadTo(496.65f, 663f, 483.82f, 663f)
                quadTo(471f, 663f, 462.5f, 671.68f)
                quadTo(454f, 680.35f, 454f, 693.18f)
                quadTo(454f, 706f, 462.68f, 714.5f)
                quadTo(471.35f, 723f, 484.18f, 723f)
                quadTo(497f, 723f, 505.5f, 714.32f)
                close()
                moveTo(454f, 612f)
                lineTo(514f, 612f)
                lineTo(514f, 388f)
                lineTo(454f, 388f)
                lineTo(454f, 612f)
                close()
                moveTo(480f, 490f)
                close()
            }
        }.build()
        return _Warning!!
    }

@Suppress("ObjectPropertyName")
private var _Warning: ImageVector? = null
