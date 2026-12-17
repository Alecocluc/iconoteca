package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Titlecase: ImageVector
    get() {
        if (_Titlecase != null) {
            return _Titlecase!!
        }
        _Titlecase = ImageVector.Builder(
            name = "Titlecase",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(354f, 700f)
                lineTo(354f, 304f)
                lineTo(224f, 304f)
                lineTo(224f, 260f)
                lineTo(532f, 260f)
                lineTo(532f, 304f)
                lineTo(402f, 304f)
                lineTo(402f, 700f)
                lineTo(354f, 700f)
                close()
                moveTo(698f, 710f)
                quadTo(663f, 710f, 639f, 684.5f)
                quadTo(615f, 659f, 615f, 624f)
                lineTo(615f, 422f)
                lineTo(560f, 422f)
                lineTo(560f, 384f)
                lineTo(615f, 384f)
                lineTo(615f, 297f)
                lineTo(659f, 297f)
                lineTo(659f, 384f)
                lineTo(734f, 384f)
                lineTo(734f, 422f)
                lineTo(659f, 422f)
                lineTo(659f, 611f)
                quadTo(659f, 634f, 671.65f, 652f)
                quadTo(684.31f, 670f, 706f, 670f)
                quadTo(713.3f, 670f, 721f, 668.65f)
                quadTo(728.7f, 667.31f, 736f, 665f)
                lineTo(736f, 705f)
                quadTo(727f, 707f, 717.5f, 708.5f)
                quadTo(708f, 710f, 698f, 710f)
                close()
            }
        }.build()
        return _Titlecase!!
    }

@Suppress("ObjectPropertyName")
private var _Titlecase: ImageVector? = null
