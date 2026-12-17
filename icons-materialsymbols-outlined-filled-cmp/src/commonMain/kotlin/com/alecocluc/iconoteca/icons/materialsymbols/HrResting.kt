package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HrResting: ImageVector
    get() {
        if (_HrResting != null) {
            return _HrResting!!
        }
        _HrResting = ImageVector.Builder(
            name = "HrResting",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 780f)
                lineTo(840f, 780f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(217f, 456f)
                quadTo(188f, 429f, 174.5f, 392f)
                quadTo(161f, 355f, 161f, 316f)
                quadTo(161f, 235f, 216.5f, 177.5f)
                quadTo(272f, 120f, 352f, 120f)
                quadTo(388f, 120f, 421f, 133f)
                quadTo(454f, 146f, 480f, 171f)
                quadTo(506f, 146f, 539f, 133f)
                quadTo(572f, 120f, 608f, 120f)
                quadTo(689f, 120f, 744.5f, 178f)
                quadTo(800f, 236f, 800f, 317f)
                quadTo(800f, 356f, 785.5f, 391.5f)
                quadTo(771f, 427f, 744f, 455f)
                lineTo(535f, 658f)
                quadTo(524f, 669f, 510f, 674.5f)
                quadTo(496f, 680f, 480f, 680f)
                quadTo(464f, 680f, 450f, 674.5f)
                quadTo(436f, 669f, 425f, 658f)
                lineTo(217f, 456f)
                close()
            }
        }.build()
        return _HrResting!!
    }

@Suppress("ObjectPropertyName")
private var _HrResting: ImageVector? = null
