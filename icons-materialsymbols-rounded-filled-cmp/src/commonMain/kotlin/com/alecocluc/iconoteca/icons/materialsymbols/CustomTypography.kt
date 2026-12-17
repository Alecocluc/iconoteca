package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CustomTypography: ImageVector
    get() {
        if (_CustomTypography != null) {
            return _CustomTypography!!
        }
        _CustomTypography = ImageVector.Builder(
            name = "CustomTypography",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(512f, 800f)
                lineTo(512f, 850f)
                quadTo(512f, 862.75f, 503.32f, 871.37f)
                quadTo(494.65f, 880f, 481.82f, 880f)
                quadTo(469f, 880f, 460.5f, 871.37f)
                quadTo(452f, 862.75f, 452f, 850f)
                lineTo(452f, 690f)
                quadTo(452f, 677.25f, 460.68f, 668.62f)
                quadTo(469.35f, 660f, 482.18f, 660f)
                quadTo(495f, 660f, 503.5f, 668.62f)
                quadTo(512f, 677.25f, 512f, 690f)
                lineTo(512f, 740f)
                lineTo(810f, 740f)
                quadTo(822.75f, 740f, 831.38f, 748.68f)
                quadTo(840f, 757.35f, 840f, 770.18f)
                quadTo(840f, 783f, 831.38f, 791.5f)
                quadTo(822.75f, 800f, 810f, 800f)
                lineTo(512f, 800f)
                close()
                moveTo(150f, 800f)
                quadTo(137.25f, 800f, 128.63f, 791.32f)
                quadTo(120f, 782.65f, 120f, 769.82f)
                quadTo(120f, 757f, 128.63f, 748.5f)
                quadTo(137.25f, 740f, 150f, 740f)
                lineTo(363f, 740f)
                quadTo(376f, 740f, 384f, 748.68f)
                quadTo(392f, 757.35f, 392f, 770.18f)
                quadTo(392f, 783f, 383.38f, 791.5f)
                quadTo(374.75f, 800f, 362f, 800f)
                lineTo(150f, 800f)
                close()
                moveTo(376f, 436f)
                lineTo(585f, 436f)
                lineTo(623f, 540f)
                quadTo(626f, 548.8f, 633.5f, 554.4f)
                quadTo(641f, 560f, 651.13f, 560f)
                quadTo(668f, 560f, 677f, 546.5f)
                quadTo(686f, 533f, 680f, 518f)
                lineTo(519f, 99f)
                quadTo(516f, 90f, 508.4f, 85f)
                quadTo(500.79f, 80f, 490.91f, 80f)
                lineTo(468.09f, 80f)
                quadTo(458.21f, 80f, 450.6f, 85.5f)
                quadTo(443f, 91f, 440f, 100f)
                lineTo(280f, 518f)
                quadTo(274f, 533f, 283.24f, 546.5f)
                quadTo(292.48f, 560f, 308.55f, 560f)
                quadTo(319f, 560f, 327f, 554f)
                quadTo(335f, 548f, 339f, 539f)
                lineTo(376f, 436f)
                close()
                moveTo(397f, 381f)
                lineTo(479f, 151f)
                lineTo(481f, 151f)
                lineTo(563f, 381f)
                lineTo(397f, 381f)
                close()
            }
        }.build()
        return _CustomTypography!!
    }

@Suppress("ObjectPropertyName")
private var _CustomTypography: ImageVector? = null
