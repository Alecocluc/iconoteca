package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Siren: ImageVector
    get() {
        if (_Siren != null) {
            return _Siren!!
        }
        _Siren = ImageVector.Builder(
            name = "Siren",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 675f)
                lineTo(140f, 675f)
                lineTo(140f, 780f)
                close()
                moveTo(387f, 397.5f)
                quadTo(387f, 358.93f, 414f, 331.47f)
                quadTo(441f, 304f, 480f, 304f)
                quadTo(492.75f, 304f, 501.38f, 295.32f)
                quadTo(510f, 286.65f, 510f, 273.82f)
                quadTo(510f, 261f, 501.38f, 252.5f)
                quadTo(492.75f, 244f, 480f, 244f)
                quadTo(416f, 244f, 371.5f, 289.24f)
                quadTo(327f, 334.47f, 327f, 398f)
                lineTo(327f, 491f)
                quadTo(327f, 503.75f, 335.68f, 512.37f)
                quadTo(344.35f, 521f, 357.18f, 521f)
                quadTo(370f, 521f, 378.5f, 512.37f)
                quadTo(387f, 503.75f, 387f, 491f)
                lineTo(387f, 397.5f)
                close()
                moveTo(480f, 675f)
                close()
                moveTo(263f, 615f)
                lineTo(697f, 615f)
                lineTo(697f, 397.5f)
                quadTo(697f, 307.24f, 634f, 243.62f)
                quadTo(571f, 180f, 480f, 180f)
                quadTo(389f, 180f, 326f, 243.62f)
                quadTo(263f, 307.24f, 263f, 397.5f)
                lineTo(263f, 615f)
                close()
                moveTo(140f, 840f)
                quadTo(115.25f, 840f, 97.63f, 822.37f)
                quadTo(80f, 804.75f, 80f, 780f)
                lineTo(80f, 675f)
                quadTo(80f, 650.25f, 97.63f, 632.62f)
                quadTo(115.25f, 615f, 140f, 615f)
                lineTo(203f, 615f)
                lineTo(203f, 398f)
                quadTo(203f, 283f, 284f, 201.5f)
                quadTo(365f, 120f, 480f, 120f)
                quadTo(595f, 120f, 676f, 201.5f)
                quadTo(757f, 283f, 757f, 398f)
                lineTo(757f, 615f)
                lineTo(820f, 615f)
                quadTo(844.75f, 615f, 862.38f, 632.62f)
                quadTo(880f, 650.25f, 880f, 675f)
                lineTo(880f, 780f)
                quadTo(880f, 804.75f, 862.38f, 822.37f)
                quadTo(844.75f, 840f, 820f, 840f)
                lineTo(140f, 840f)
                close()
                moveTo(480f, 615f)
                close()
            }
        }.build()
        return _Siren!!
    }

@Suppress("ObjectPropertyName")
private var _Siren: ImageVector? = null
