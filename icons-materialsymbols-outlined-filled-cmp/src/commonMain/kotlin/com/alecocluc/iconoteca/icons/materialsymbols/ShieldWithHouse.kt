package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ShieldWithHouse: ImageVector
    get() {
        if (_ShieldWithHouse != null) {
            return _ShieldWithHouse!!
        }
        _ShieldWithHouse = ImageVector.Builder(
            name = "ShieldWithHouse",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 368f)
                lineTo(774f, 596f)
                quadTo(748f, 681f, 689.5f, 748f)
                quadTo(631f, 815f, 550f, 853f)
                lineTo(550f, 610f)
                lineTo(410f, 610f)
                lineTo(410f, 852f)
                quadTo(329f, 814f, 270.5f, 747f)
                quadTo(212f, 680f, 186f, 595f)
                lineTo(480f, 368f)
                close()
                moveTo(480f, 79f)
                lineTo(800f, 199f)
                lineTo(800f, 437f)
                quadTo(800f, 459f, 797.5f, 485.5f)
                quadTo(795f, 512f, 790f, 533f)
                lineTo(480f, 293f)
                lineTo(170f, 533f)
                quadTo(165f, 512f, 162.5f, 485.5f)
                quadTo(160f, 459f, 160f, 437f)
                lineTo(160f, 199f)
                lineTo(480f, 79f)
                close()
            }
        }.build()
        return _ShieldWithHouse!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldWithHouse: ImageVector? = null
