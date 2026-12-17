package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PowerOff: ImageVector
    get() {
        if (_PowerOff != null) {
            return _PowerOff!!
        }
        _PowerOff = ImageVector.Builder(
            name = "PowerOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(382f, 840f)
                lineTo(382f, 722f)
                lineTo(240f, 566f)
                lineTo(240f, 351f)
                quadTo(240f, 326f, 257f, 308.5f)
                quadTo(274f, 291f, 298f, 291f)
                lineTo(298f, 375f)
                lineTo(67f, 144f)
                lineTo(109f, 102f)
                lineTo(859f, 852f)
                lineTo(817f, 894f)
                lineTo(610f, 687f)
                lineTo(578f, 722f)
                lineTo(578f, 840f)
                lineTo(382f, 840f)
                close()
                moveTo(692f, 600f)
                lineTo(342f, 250f)
                lineTo(342f, 120f)
                lineTo(402f, 120f)
                lineTo(402f, 291f)
                lineTo(558f, 291f)
                lineTo(558f, 120f)
                lineTo(618f, 120f)
                lineTo(618f, 321f)
                lineTo(588f, 291f)
                lineTo(660f, 291f)
                quadTo(685f, 291f, 702.5f, 308.5f)
                quadTo(720f, 326f, 720f, 351f)
                lineTo(720f, 568f)
                lineTo(692f, 600f)
                close()
            }
        }.build()
        return _PowerOff!!
    }

@Suppress("ObjectPropertyName")
private var _PowerOff: ImageVector? = null
