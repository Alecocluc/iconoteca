package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Trolley: ImageVector
    get() {
        if (_Trolley != null) {
            return _Trolley!!
        }
        _Trolley = ImageVector.Builder(
            name = "Trolley",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 700f)
                lineTo(160f, 180f)
                lineTo(80f, 180f)
                lineTo(80f, 120f)
                lineTo(220f, 120f)
                lineTo(220f, 640f)
                lineTo(840f, 640f)
                lineTo(840f, 700f)
                lineTo(160f, 700f)
                close()
                moveTo(219.12f, 880f)
                quadTo(194f, 880f, 177f, 862.32f)
                quadTo(160f, 844.65f, 160f, 819.82f)
                quadTo(160f, 795f, 177f, 777.5f)
                quadTo(194f, 760f, 219.12f, 760f)
                quadTo(244.23f, 760f, 262.12f, 777.68f)
                quadTo(280f, 795.35f, 280f, 820.18f)
                quadTo(280f, 845f, 262.12f, 862.5f)
                quadTo(244.23f, 880f, 219.12f, 880f)
                close()
                moveTo(290f, 570f)
                lineTo(290f, 350f)
                lineTo(510f, 350f)
                lineTo(510f, 570f)
                lineTo(290f, 570f)
                close()
                moveTo(350f, 510f)
                lineTo(450f, 510f)
                lineTo(450f, 410f)
                lineTo(350f, 410f)
                lineTo(350f, 510f)
                close()
                moveTo(570f, 570f)
                lineTo(570f, 350f)
                lineTo(790f, 350f)
                lineTo(790f, 570f)
                lineTo(570f, 570f)
                close()
                moveTo(630f, 510f)
                lineTo(730f, 510f)
                lineTo(730f, 410f)
                lineTo(630f, 410f)
                lineTo(630f, 510f)
                close()
                moveTo(737.5f, 862.32f)
                quadTo(720f, 844.65f, 720f, 819.82f)
                quadTo(720f, 795f, 737.68f, 777.5f)
                quadTo(755.35f, 760f, 780.18f, 760f)
                quadTo(805f, 760f, 822.5f, 777.68f)
                quadTo(840f, 795.35f, 840f, 820.18f)
                quadTo(840f, 845f, 822.32f, 862.5f)
                quadTo(804.65f, 880f, 779.82f, 880f)
                quadTo(755f, 880f, 737.5f, 862.32f)
                close()
                moveTo(350f, 510f)
                lineTo(450f, 510f)
                lineTo(350f, 510f)
                close()
                moveTo(630f, 510f)
                lineTo(730f, 510f)
                lineTo(630f, 510f)
                close()
            }
        }.build()
        return _Trolley!!
    }

@Suppress("ObjectPropertyName")
private var _Trolley: ImageVector? = null
