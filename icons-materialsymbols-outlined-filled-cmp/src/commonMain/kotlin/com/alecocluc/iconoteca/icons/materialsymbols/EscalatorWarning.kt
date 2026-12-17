package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.EscalatorWarning: ImageVector
    get() {
        if (_EscalatorWarning != null) {
            return _EscalatorWarning!!
        }
        _EscalatorWarning = ImageVector.Builder(
            name = "EscalatorWarning",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208.5f, 211.58f)
                quadTo(187f, 190.16f, 187f, 160.08f)
                quadTo(187f, 130f, 208.42f, 108.5f)
                quadTo(229.84f, 87f, 259.92f, 87f)
                quadTo(290f, 87f, 311.5f, 108.42f)
                quadTo(333f, 129.84f, 333f, 159.92f)
                quadTo(333f, 190f, 311.58f, 211.5f)
                quadTo(290.16f, 233f, 260.08f, 233f)
                quadTo(230f, 233f, 208.5f, 211.58f)
                close()
                moveTo(695f, 460f)
                quadTo(670f, 460f, 652.5f, 442.5f)
                quadTo(635f, 425f, 635f, 400f)
                quadTo(635f, 375f, 652.5f, 357.5f)
                quadTo(670f, 340f, 695f, 340f)
                quadTo(720f, 340f, 737.5f, 357.5f)
                quadTo(755f, 375f, 755f, 400f)
                quadTo(755f, 425f, 737.5f, 442.5f)
                quadTo(720f, 460f, 695f, 460f)
                close()
                moveTo(190f, 880f)
                lineTo(190f, 590f)
                lineTo(120f, 590f)
                lineTo(120f, 340f)
                quadTo(120f, 315.25f, 137.63f, 297.62f)
                quadTo(155.25f, 280f, 180f, 280f)
                lineTo(332f, 280f)
                quadTo(349.45f, 280f, 363.72f, 289f)
                quadTo(378f, 298f, 386f, 314f)
                lineTo(522f, 592f)
                lineTo(595f, 514f)
                quadTo(601f, 507f, 609.36f, 503.5f)
                quadTo(617.71f, 500f, 627f, 500f)
                lineTo(756f, 500f)
                quadTo(774.33f, 500f, 787.17f, 512.83f)
                quadTo(800f, 525.67f, 800f, 544f)
                lineTo(800f, 710f)
                lineTo(750f, 710f)
                lineTo(750f, 880f)
                lineTo(610f, 880f)
                lineTo(610f, 577f)
                lineTo(551f, 640f)
                lineTo(481f, 640f)
                lineTo(350f, 377f)
                lineTo(350f, 880f)
                lineTo(190f, 880f)
                close()
            }
        }.build()
        return _EscalatorWarning!!
    }

@Suppress("ObjectPropertyName")
private var _EscalatorWarning: ImageVector? = null
