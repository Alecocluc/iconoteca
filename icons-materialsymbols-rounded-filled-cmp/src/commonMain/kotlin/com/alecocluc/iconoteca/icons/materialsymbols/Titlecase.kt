package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Titlecase: ImageVector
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
                moveTo(354f, 677f)
                lineTo(354f, 304f)
                lineTo(247f, 304f)
                quadTo(238f, 304f, 231f, 297.5f)
                quadTo(224f, 291f, 224f, 282f)
                quadTo(224f, 273f, 231f, 266.5f)
                quadTo(238f, 260f, 247f, 260f)
                lineTo(510f, 260f)
                quadTo(519f, 260f, 525.5f, 266.5f)
                quadTo(532f, 273f, 532f, 282f)
                quadTo(532f, 291f, 525.5f, 297.5f)
                quadTo(519f, 304f, 510f, 304f)
                lineTo(402f, 304f)
                lineTo(402f, 677f)
                quadTo(402f, 687f, 395f, 693.5f)
                quadTo(388f, 700f, 378f, 700f)
                quadTo(368f, 700f, 361f, 693.5f)
                quadTo(354f, 687f, 354f, 677f)
                close()
                moveTo(615f, 422f)
                lineTo(579f, 422f)
                quadTo(571f, 422f, 565.5f, 416.5f)
                quadTo(560f, 411f, 560f, 403f)
                quadTo(560f, 395f, 565.5f, 389.5f)
                quadTo(571f, 384f, 579f, 384f)
                lineTo(615f, 384f)
                lineTo(615f, 319f)
                quadTo(615f, 310f, 621.5f, 303.5f)
                quadTo(628f, 297f, 637f, 297f)
                quadTo(646f, 297f, 652.5f, 303.5f)
                quadTo(659f, 310f, 659f, 319f)
                lineTo(659f, 384f)
                lineTo(715f, 384f)
                quadTo(723f, 384f, 728.5f, 389.5f)
                quadTo(734f, 395f, 734f, 403f)
                quadTo(734f, 411f, 728.5f, 416.5f)
                quadTo(723f, 422f, 715f, 422f)
                lineTo(659f, 422f)
                lineTo(659f, 611f)
                quadTo(659f, 637f, 671.5f, 653.5f)
                quadTo(684f, 670f, 704f, 670f)
                quadTo(709f, 670f, 713f, 669.5f)
                quadTo(717f, 669f, 722f, 669f)
                quadTo(730f, 669f, 734.5f, 674.5f)
                quadTo(739f, 680f, 739f, 689f)
                quadTo(739f, 697f, 734f, 702f)
                quadTo(729f, 707f, 719f, 709f)
                quadTo(714f, 711f, 708.5f, 710.5f)
                quadTo(703f, 710f, 698f, 710f)
                quadTo(663f, 710f, 639f, 685f)
                quadTo(615f, 660f, 615f, 624f)
                lineTo(615f, 422f)
                close()
            }
        }.build()
        return _Titlecase!!
    }

@Suppress("ObjectPropertyName")
private var _Titlecase: ImageVector? = null
