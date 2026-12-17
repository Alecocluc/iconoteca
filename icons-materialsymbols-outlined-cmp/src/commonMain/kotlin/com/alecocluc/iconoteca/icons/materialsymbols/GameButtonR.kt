package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.GameButtonR: ImageVector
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
                moveTo(373f, 620f)
                lineTo(423f, 620f)
                lineTo(423f, 511f)
                lineTo(466f, 511f)
                lineTo(530f, 620f)
                lineTo(588f, 620f)
                lineTo(511f, 496f)
                quadTo(537f, 485f, 550f, 467f)
                quadTo(563f, 449f, 563f, 422.74f)
                quadTo(563f, 382f, 536.78f, 360.5f)
                quadTo(510.56f, 339f, 460f, 339f)
                lineTo(373f, 339f)
                lineTo(373f, 620f)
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
                moveTo(80f, 800f)
                lineTo(80f, 314f)
                quadTo(80f, 250.47f, 124.5f, 205.24f)
                quadTo(169f, 160f, 233f, 160f)
                lineTo(727f, 160f)
                quadTo(791f, 160f, 835.5f, 205.24f)
                quadTo(880f, 250.47f, 880f, 314f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 314f)
                quadTo(820f, 275.22f, 792.68f, 247.61f)
                quadTo(765.36f, 220f, 727f, 220f)
                lineTo(233f, 220f)
                quadTo(194.64f, 220f, 167.32f, 247.61f)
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
