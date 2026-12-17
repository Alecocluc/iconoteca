package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AdOff: ImageVector
    get() {
        if (_AdOff != null) {
            return _AdOff!!
        }
        _AdOff = ImageVector.Builder(
            name = "AdOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 209f)
                lineTo(87f, 176f)
                quadTo(78f, 167f, 78.5f, 154.5f)
                quadTo(79f, 142f, 88f, 133f)
                quadTo(97f, 124f, 109.5f, 124f)
                quadTo(122f, 124f, 131f, 133f)
                lineTo(837f, 840f)
                quadTo(846f, 849f, 846f, 861f)
                quadTo(846f, 873f, 837f, 882.39f)
                quadTo(828f, 891f, 815.5f, 891f)
                quadTo(803f, 891f, 794f, 882f)
                lineTo(751f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(691f, 780f)
                lineTo(180f, 268f)
                lineTo(180f, 780f)
                close()
                moveTo(810.18f, 725f)
                quadTo(799f, 725f, 789.5f, 717.32f)
                quadTo(780f, 709.63f, 780f, 695f)
                lineTo(780f, 277f)
                lineTo(384f, 277f)
                quadTo(371.56f, 277f, 360.28f, 272f)
                quadTo(349f, 267f, 341f, 259f)
                lineTo(253f, 171f)
                quadTo(246f, 164f, 245f, 155.5f)
                quadTo(244f, 147f, 247f, 139f)
                quadTo(250f, 131f, 256.75f, 125.5f)
                quadTo(263.5f, 120f, 274f, 120f)
                lineTo(780f, 120f)
                quadTo(804.75f, 120f, 822.38f, 137.62f)
                quadTo(840f, 155.25f, 840f, 180f)
                lineTo(840f, 695f)
                quadTo(840f, 710f, 830.68f, 717.5f)
                quadTo(821.36f, 725f, 810.18f, 725f)
                close()
            }
        }.build()
        return _AdOff!!
    }

@Suppress("ObjectPropertyName")
private var _AdOff: ImageVector? = null
