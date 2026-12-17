package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Power: ImageVector
    get() {
        if (_Power != null) {
            return _Power!!
        }
        _Power = ImageVector.Builder(
            name = "Power",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(442f, 780f)
                lineTo(518f, 780f)
                lineTo(518f, 698f)
                lineTo(660f, 542f)
                lineTo(660f, 351f)
                lineTo(300f, 351f)
                lineTo(300f, 542f)
                lineTo(442f, 697.7f)
                lineTo(442f, 780f)
                close()
                moveTo(382f, 840f)
                lineTo(382f, 722f)
                lineTo(240f, 566f)
                lineTo(240f, 351f)
                quadTo(240f, 326.25f, 257.63f, 308.62f)
                quadTo(275.25f, 291f, 300f, 291f)
                lineTo(372f, 291f)
                lineTo(342f, 321f)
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
                lineTo(720f, 566f)
                lineTo(578f, 722f)
                lineTo(578f, 840f)
                lineTo(382f, 840f)
                close()
                moveTo(480f, 565f)
                close()
            }
        }.build()
        return _Power!!
    }

@Suppress("ObjectPropertyName")
private var _Power: ImageVector? = null
