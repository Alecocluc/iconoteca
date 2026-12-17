package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BoltBoost: ImageVector
    get() {
        if (_BoltBoost != null) {
            return _BoltBoost!!
        }
        _BoltBoost = ImageVector.Builder(
            name = "BoltBoost",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(536f, 840f)
                lineTo(578f, 551f)
                lineTo(338f, 551f)
                lineTo(654f, 120f)
                lineTo(676f, 120f)
                lineTo(634f, 408f)
                lineTo(875f, 408f)
                lineTo(559f, 840f)
                lineTo(536f, 840f)
                close()
                moveTo(120f, 716f)
                lineTo(120f, 656f)
                lineTo(455f, 656f)
                lineTo(446f, 716f)
                lineTo(120f, 716f)
                close()
                moveTo(80f, 510f)
                lineTo(80f, 450f)
                lineTo(279f, 450f)
                lineTo(239f, 510f)
                lineTo(80f, 510f)
                close()
                moveTo(160f, 303f)
                lineTo(160f, 243f)
                lineTo(431f, 243f)
                lineTo(387f, 303f)
                lineTo(160f, 303f)
                close()
            }
        }.build()
        return _BoltBoost!!
    }

@Suppress("ObjectPropertyName")
private var _BoltBoost: ImageVector? = null
