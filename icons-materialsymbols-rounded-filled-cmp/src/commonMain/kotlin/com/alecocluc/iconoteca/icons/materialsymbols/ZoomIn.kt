package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ZoomIn: ImageVector
    get() {
        if (_ZoomIn != null) {
            return _ZoomIn!!
        }
        _ZoomIn = ImageVector.Builder(
            name = "ZoomIn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(346f, 404f)
                lineTo(294f, 404f)
                quadTo(281.25f, 404f, 272.63f, 395.32f)
                quadTo(264f, 386.65f, 264f, 373.82f)
                quadTo(264f, 361f, 272.63f, 352.5f)
                quadTo(281.25f, 344f, 294f, 344f)
                lineTo(346f, 344f)
                lineTo(346f, 293f)
                quadTo(346f, 280.25f, 354.68f, 271.62f)
                quadTo(363.35f, 263f, 376.18f, 263f)
                quadTo(389f, 263f, 397.5f, 271.62f)
                quadTo(406f, 280.25f, 406f, 293f)
                lineTo(406f, 344f)
                lineTo(457f, 344f)
                quadTo(469.75f, 344f, 478.38f, 352.68f)
                quadTo(487f, 361.35f, 487f, 374.18f)
                quadTo(487f, 387f, 478.38f, 395.5f)
                quadTo(469.75f, 404f, 457f, 404f)
                lineTo(406f, 404f)
                lineTo(406f, 456f)
                quadTo(406f, 468.75f, 397.32f, 477.37f)
                quadTo(388.65f, 486f, 375.82f, 486f)
                quadTo(363f, 486f, 354.5f, 477.37f)
                quadTo(346f, 468.75f, 346f, 456f)
                lineTo(346f, 404f)
                close()
                moveTo(378f, 631f)
                quadTo(269.84f, 631f, 194.92f, 556f)
                quadTo(120f, 481f, 120f, 375f)
                quadTo(120f, 269f, 195f, 194f)
                quadTo(270f, 119f, 376.5f, 119f)
                quadTo(483f, 119f, 557.5f, 194f)
                quadTo(632f, 269f, 632f, 375.15f)
                quadTo(632f, 418f, 618f, 458f)
                quadTo(604f, 498f, 576f, 533f)
                lineTo(818f, 773f)
                quadTo(827f, 781.56f, 827f, 794.78f)
                quadTo(827f, 808f, 818f, 817f)
                quadTo(809f, 826f, 795.78f, 826f)
                quadTo(782.56f, 826f, 774f, 817f)
                lineTo(533f, 576f)
                quadTo(503f, 602f, 463.04f, 616.5f)
                quadTo(423.08f, 631f, 378f, 631f)
                close()
                moveTo(377f, 571f)
                quadTo(458.25f, 571f, 515.13f, 513.5f)
                quadTo(572f, 456f, 572f, 375f)
                quadTo(572f, 294f, 515.13f, 236.5f)
                quadTo(458.25f, 179f, 377f, 179f)
                quadTo(294.92f, 179f, 237.46f, 236.5f)
                quadTo(180f, 294f, 180f, 375f)
                quadTo(180f, 456f, 237.46f, 513.5f)
                quadTo(294.92f, 571f, 377f, 571f)
                close()
            }
        }.build()
        return _ZoomIn!!
    }

@Suppress("ObjectPropertyName")
private var _ZoomIn: ImageVector? = null
