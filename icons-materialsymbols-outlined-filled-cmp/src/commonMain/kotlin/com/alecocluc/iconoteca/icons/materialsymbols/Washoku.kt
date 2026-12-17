package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Washoku: ImageVector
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
                moveTo(281f, 840f)
                lineTo(219f, 653f)
                quadTo(182f, 633f, 156.5f, 600.5f)
                quadTo(131f, 568f, 120f, 527f)
                lineTo(90f, 415f)
                lineTo(870f, 415f)
                lineTo(840f, 527f)
                quadTo(829f, 568f, 804f, 600.5f)
                quadTo(779f, 633f, 742f, 653f)
                lineTo(679f, 840f)
                lineTo(281f, 840f)
                close()
                moveTo(801f, 315f)
                lineTo(160f, 315f)
                quadTo(160f, 268f, 190f, 235f)
                quadTo(220f, 202f, 274f, 202f)
                lineTo(314f, 202f)
                quadTo(332f, 164f, 365.5f, 142f)
                quadTo(399f, 120f, 440f, 120f)
                quadTo(489f, 120f, 525.5f, 152f)
                quadTo(562f, 184f, 573f, 237f)
                quadTo(596f, 210f, 622.5f, 196f)
                quadTo(649f, 182f, 679f, 182f)
                quadTo(730f, 182f, 765.5f, 217.5f)
                quadTo(801f, 253f, 801f, 304f)
                lineTo(801f, 315f)
                close()
            }
        }.build()
        return _Washoku!!
    }

@Suppress("ObjectPropertyName")
private var _Washoku: ImageVector? = null
