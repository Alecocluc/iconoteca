package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Washoku: ImageVector
    get() {
        if (_Washoku != null) {
            return _Washoku!!
        }
        _Washoku = ImageVector.Builder(
            name = "Washoku",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(324f, 840f)
                quadTo(304.5f, 840f, 288.75f, 828.82f)
                quadTo(273f, 817.64f, 267f, 799f)
                lineTo(219f, 653f)
                quadTo(182.26f, 633.31f, 156.74f, 600.83f)
                quadTo(131.23f, 568.34f, 120f, 527f)
                lineTo(105f, 472f)
                quadTo(99f, 450f, 112.5f, 432.5f)
                quadTo(126f, 415f, 149f, 415f)
                lineTo(811f, 415f)
                quadTo(834f, 415f, 847.5f, 432.5f)
                quadTo(861f, 450f, 855f, 472f)
                lineTo(840f, 527f)
                quadTo(829f, 568.22f, 804f, 600.61f)
                quadTo(779f, 633f, 742f, 653f)
                lineTo(693f, 799f)
                quadTo(687f, 817f, 671.25f, 828.5f)
                quadTo(655.5f, 840f, 636f, 840f)
                lineTo(324f, 840f)
                close()
                moveTo(801f, 315f)
                lineTo(160f, 315f)
                quadTo(160f, 268f, 190f, 235f)
                quadTo(220f, 202f, 274f, 202f)
                lineTo(314f, 202f)
                quadTo(332f, 164f, 365.57f, 142f)
                quadTo(399.14f, 120f, 440f, 120f)
                quadTo(489f, 120f, 525.5f, 152f)
                quadTo(562f, 184f, 573f, 237f)
                quadTo(596f, 210f, 622.6f, 196f)
                quadTo(649.21f, 182f, 679f, 182f)
                quadTo(730.07f, 182f, 765.53f, 217.66f)
                quadTo(801f, 253.32f, 801f, 304f)
                lineTo(801f, 315f)
                close()
            }
        }.build()
        return _Washoku!!
    }

@Suppress("ObjectPropertyName")
private var _Washoku: ImageVector? = null
