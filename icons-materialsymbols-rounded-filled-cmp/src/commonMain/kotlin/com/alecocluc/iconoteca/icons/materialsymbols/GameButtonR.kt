package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.GameButtonR: ImageVector
    get() {
        if (_GameButtonR != null) {
            return _GameButtonR!!
        }
        _GameButtonR = ImageVector.Builder(
            name = "GameButtonR",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(416f, 613f)
                quadTo(423f, 606f, 423f, 595f)
                lineTo(423f, 511f)
                lineTo(466f, 511f)
                lineTo(523f, 609f)
                quadTo(526f, 614f, 531f, 617f)
                quadTo(536f, 620f, 543f, 620f)
                quadTo(557f, 620f, 564.5f, 607.5f)
                quadTo(572f, 595f, 564f, 583f)
                lineTo(511f, 496f)
                quadTo(537f, 485f, 550f, 467f)
                quadTo(563f, 449f, 563f, 423f)
                quadTo(563f, 382f, 537f, 360.5f)
                quadTo(511f, 339f, 460f, 339f)
                lineTo(403f, 339f)
                quadTo(390f, 339f, 381.5f, 347.5f)
                quadTo(373f, 356f, 373f, 369f)
                lineTo(373f, 596f)
                quadTo(373f, 607f, 380f, 613.5f)
                quadTo(387f, 620f, 398f, 620f)
                quadTo(409f, 620f, 416f, 613f)
                close()
                moveTo(423f, 467f)
                lineTo(423f, 384f)
                lineTo(458f, 384f)
                quadTo(484f, 384f, 498f, 395f)
                quadTo(512f, 406f, 512f, 426f)
                quadTo(512f, 446f, 497f, 456.5f)
                quadTo(482f, 467f, 453f, 467f)
                lineTo(423f, 467f)
                close()
                moveTo(80f, 740f)
                lineTo(80f, 314f)
                quadTo(80f, 250f, 124.5f, 205f)
                quadTo(169f, 160f, 233f, 160f)
                lineTo(727f, 160f)
                quadTo(791f, 160f, 835.5f, 205f)
                quadTo(880f, 250f, 880f, 314f)
                lineTo(880f, 740f)
                quadTo(880f, 765f, 862.5f, 782.5f)
                quadTo(845f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                quadTo(115f, 800f, 97.5f, 782.5f)
                quadTo(80f, 765f, 80f, 740f)
                close()
            }
        }.build()
        return _GameButtonR!!
    }

@Suppress("ObjectPropertyName")
private var _GameButtonR: ImageVector? = null
