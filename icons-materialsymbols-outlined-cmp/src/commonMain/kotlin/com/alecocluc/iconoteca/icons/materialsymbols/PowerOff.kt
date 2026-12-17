package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PowerOff: ImageVector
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
                lineTo(358f, 351f)
                lineTo(300f, 351f)
                lineTo(300f, 542f)
                lineTo(442f, 697.7f)
                lineTo(442f, 780f)
                lineTo(518f, 780f)
                lineTo(518f, 698f)
                lineTo(567f, 644f)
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
                lineTo(660f, 568f)
                lineTo(660f, 351f)
                lineTo(443f, 351f)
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
                quadTo(684.75f, 291f, 702.38f, 308.62f)
                quadTo(720f, 326.25f, 720f, 351f)
                lineTo(720f, 568f)
                lineTo(692f, 600f)
                close()
                moveTo(553f, 461f)
                close()
                moveTo(439f, 516f)
                close()
            }
        }.build()
        return _PowerOff!!
    }

@Suppress("ObjectPropertyName")
private var _PowerOff: ImageVector? = null
