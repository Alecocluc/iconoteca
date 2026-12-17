package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.GameButtonR: ImageVector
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
                quadTo(526.47f, 614f, 531.23f, 617f)
                quadTo(536f, 620f, 543f, 620f)
                quadTo(557f, 620f, 564.5f, 607.5f)
                quadTo(572f, 595f, 564f, 583f)
                lineTo(511f, 496f)
                quadTo(537f, 485f, 550f, 467f)
                quadTo(563f, 449f, 563f, 422.74f)
                quadTo(563f, 382f, 536.78f, 360.5f)
                quadTo(510.56f, 339f, 460f, 339f)
                lineTo(403f, 339f)
                quadTo(390.25f, 339f, 381.63f, 347.62f)
                quadTo(373f, 356.25f, 373f, 369f)
                lineTo(373f, 596f)
                quadTo(373f, 607f, 380f, 613.5f)
                quadTo(387f, 620f, 398f, 620f)
                quadTo(409f, 620f, 416f, 613f)
                close()
                moveTo(423f, 467f)
                lineTo(423f, 384f)
                lineTo(458f, 384f)
                quadTo(484f, 384f, 498f, 395.1f)
                quadTo(512f, 406.21f, 512f, 425.64f)
                quadTo(512f, 446f, 496.79f, 456.5f)
                quadTo(481.58f, 467f, 453f, 467f)
                lineTo(423f, 467f)
                close()
                moveTo(80f, 740f)
                lineTo(80f, 314f)
                quadTo(80f, 250.47f, 124.5f, 205.24f)
                quadTo(169f, 160f, 233f, 160f)
                lineTo(727f, 160f)
                quadTo(791f, 160f, 835.5f, 205.24f)
                quadTo(880f, 250.47f, 880f, 314f)
                lineTo(880f, 740f)
                quadTo(880f, 764.75f, 862.38f, 782.37f)
                quadTo(844.75f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                quadTo(115.25f, 800f, 97.63f, 782.37f)
                quadTo(80f, 764.75f, 80f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 314f)
                quadTo(820f, 275.22f, 793f, 247.61f)
                quadTo(766f, 220f, 727f, 220f)
                lineTo(233f, 220f)
                quadTo(194f, 220f, 167f, 247.61f)
                quadTo(140f, 275.22f, 140f, 314f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _GameButtonR!!
    }

@Suppress("ObjectPropertyName")
private var _GameButtonR: ImageVector? = null
