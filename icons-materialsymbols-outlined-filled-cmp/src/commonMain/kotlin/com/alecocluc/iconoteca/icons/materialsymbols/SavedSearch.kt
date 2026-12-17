package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SavedSearch: ImageVector
    get() {
        if (_SavedSearch != null) {
            return _SavedSearch!!
        }
        _SavedSearch = ImageVector.Builder(
            name = "SavedSearch",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(796f, 839f)
                lineTo(533f, 576f)
                quadTo(503f, 602f, 463f, 616.5f)
                quadTo(423f, 631f, 378f, 631f)
                quadTo(270f, 631f, 195f, 556f)
                quadTo(120f, 481f, 120f, 375f)
                quadTo(120f, 269f, 195f, 194f)
                quadTo(270f, 119f, 377f, 119f)
                quadTo(483f, 119f, 557.5f, 194f)
                quadTo(632f, 269f, 632f, 375f)
                quadTo(632f, 418f, 618f, 458f)
                quadTo(604f, 498f, 576f, 533f)
                lineTo(840f, 795f)
                lineTo(796f, 839f)
                close()
                moveTo(377f, 571f)
                quadTo(458f, 571f, 515f, 513.5f)
                quadTo(572f, 456f, 572f, 375f)
                quadTo(572f, 294f, 515f, 236.5f)
                quadTo(458f, 179f, 377f, 179f)
                quadTo(295f, 179f, 237.5f, 236.5f)
                quadTo(180f, 294f, 180f, 375f)
                quadTo(180f, 456f, 237.5f, 513.5f)
                quadTo(295f, 571f, 377f, 571f)
                close()
                moveTo(303f, 482f)
                lineTo(332f, 395f)
                lineTo(259f, 339f)
                lineTo(346f, 339f)
                lineTo(376f, 252f)
                lineTo(406f, 339f)
                lineTo(492f, 339f)
                lineTo(419f, 395f)
                lineTo(448f, 482f)
                lineTo(376f, 427f)
                lineTo(303f, 482f)
                close()
            }
        }.build()
        return _SavedSearch!!
    }

@Suppress("ObjectPropertyName")
private var _SavedSearch: ImageVector? = null
