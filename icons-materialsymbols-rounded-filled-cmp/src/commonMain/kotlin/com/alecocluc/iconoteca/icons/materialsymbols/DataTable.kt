package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.DataTable: ImageVector
    get() {
        if (_DataTable != null) {
            return _DataTable!!
        }
        _DataTable = ImageVector.Builder(
            name = "DataTable",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 332f)
                lineTo(840f, 332f)
                lineTo(840f, 205f)
                quadTo(840f, 186.25f, 826.88f, 173.12f)
                quadTo(813.75f, 160f, 795f, 160f)
                lineTo(165f, 160f)
                quadTo(146.25f, 160f, 133.13f, 173.12f)
                quadTo(120f, 186.25f, 120f, 205f)
                lineTo(120f, 332f)
                close()
                moveTo(120f, 566f)
                lineTo(840f, 566f)
                lineTo(840f, 394f)
                lineTo(120f, 394f)
                lineTo(120f, 566f)
                close()
                moveTo(165f, 800f)
                lineTo(795f, 800f)
                quadTo(813.75f, 800f, 826.88f, 786.87f)
                quadTo(840f, 773.75f, 840f, 755f)
                lineTo(840f, 628f)
                lineTo(120f, 628f)
                lineTo(120f, 755f)
                quadTo(120f, 773.75f, 133.13f, 786.87f)
                quadTo(146.25f, 800f, 165f, 800f)
                close()
                moveTo(191.5f, 267.32f)
                quadTo(183f, 258.65f, 183f, 245.82f)
                quadTo(183f, 233f, 191.68f, 224.5f)
                quadTo(200.35f, 216f, 213.18f, 216f)
                quadTo(226f, 216f, 234.5f, 224.68f)
                quadTo(243f, 233.35f, 243f, 246.18f)
                quadTo(243f, 259f, 234.32f, 267.5f)
                quadTo(225.65f, 276f, 212.82f, 276f)
                quadTo(200f, 276f, 191.5f, 267.32f)
                close()
                moveTo(191.5f, 501.32f)
                quadTo(183f, 492.65f, 183f, 479.82f)
                quadTo(183f, 467f, 191.68f, 458.5f)
                quadTo(200.35f, 450f, 213.18f, 450f)
                quadTo(226f, 450f, 234.5f, 458.68f)
                quadTo(243f, 467.35f, 243f, 480.18f)
                quadTo(243f, 493f, 234.32f, 501.5f)
                quadTo(225.65f, 510f, 212.82f, 510f)
                quadTo(200f, 510f, 191.5f, 501.32f)
                close()
                moveTo(191.5f, 735.32f)
                quadTo(183f, 726.65f, 183f, 713.82f)
                quadTo(183f, 701f, 191.68f, 692.5f)
                quadTo(200.35f, 684f, 213.18f, 684f)
                quadTo(226f, 684f, 234.5f, 692.68f)
                quadTo(243f, 701.35f, 243f, 714.18f)
                quadTo(243f, 727f, 234.32f, 735.5f)
                quadTo(225.65f, 744f, 212.82f, 744f)
                quadTo(200f, 744f, 191.5f, 735.32f)
                close()
            }
        }.build()
        return _DataTable!!
    }

@Suppress("ObjectPropertyName")
private var _DataTable: ImageVector? = null
