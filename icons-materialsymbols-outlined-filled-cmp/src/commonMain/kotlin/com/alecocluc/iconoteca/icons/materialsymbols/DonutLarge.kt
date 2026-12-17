package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DonutLarge: ImageVector
    get() {
        if (_DonutLarge != null) {
            return _DonutLarge!!
        }
        _DonutLarge = ImageVector.Builder(
            name = "DonutLarge",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(452f, 877f)
                quadTo(294f, 865f, 187.5f, 751.5f)
                quadTo(81f, 638f, 81f, 480f)
                quadTo(81f, 322f, 187.5f, 208.5f)
                quadTo(294f, 95f, 452f, 83f)
                lineTo(452f, 185f)
                quadTo(337f, 196f, 259.5f, 280.5f)
                quadTo(182f, 365f, 183f, 480f)
                quadTo(184f, 595f, 260.5f, 679.5f)
                quadTo(337f, 764f, 452f, 775f)
                lineTo(452f, 877f)
                close()
                moveTo(512f, 877f)
                lineTo(512f, 775f)
                quadTo(618f, 766f, 691f, 691f)
                quadTo(764f, 616f, 777f, 510f)
                lineTo(879f, 510f)
                quadTo(868f, 659f, 764.5f, 763f)
                quadTo(661f, 867f, 512f, 877f)
                close()
                moveTo(777f, 450f)
                quadTo(765f, 344f, 691.5f, 269f)
                quadTo(618f, 194f, 512f, 184f)
                lineTo(512f, 82f)
                quadTo(660f, 93f, 764f, 197f)
                quadTo(868f, 301f, 879f, 450f)
                lineTo(777f, 450f)
                close()
            }
        }.build()
        return _DonutLarge!!
    }

@Suppress("ObjectPropertyName")
private var _DonutLarge: ImageVector? = null
