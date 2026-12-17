package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ArrowSplit: ImageVector
    get() {
        if (_ArrowSplit != null) {
            return _ArrowSplit!!
        }
        _ArrowSplit = ImageVector.Builder(
            name = "ArrowSplit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 512f)
                lineTo(160f, 452f)
                lineTo(466f, 452f)
                lineTo(698f, 220f)
                lineTo(575f, 220f)
                lineTo(575f, 160f)
                lineTo(800f, 160f)
                lineTo(800f, 385f)
                lineTo(740f, 385f)
                lineTo(740f, 263f)
                lineTo(491f, 512f)
                lineTo(160f, 512f)
                close()
                moveTo(575f, 800f)
                lineTo(575f, 740f)
                lineTo(698f, 740f)
                lineTo(524f, 565f)
                lineTo(566f, 523f)
                lineTo(740f, 697f)
                lineTo(740f, 575f)
                lineTo(800f, 575f)
                lineTo(800f, 800f)
                lineTo(575f, 800f)
                close()
            }
        }.build()
        return _ArrowSplit!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSplit: ImageVector? = null
