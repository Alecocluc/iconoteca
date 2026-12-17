package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SirenOpen: ImageVector
    get() {
        if (_SirenOpen != null) {
            return _SirenOpen!!
        }
        _SirenOpen = ImageVector.Builder(
            name = "SirenOpen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                lineTo(757f, 478f)
                quadTo(749.76f, 477.33f, 742.88f, 477.17f)
                quadTo(736f, 477f, 729f, 477f)
                quadTo(625.84f, 477f, 552.92f, 549.48f)
                quadTo(480f, 621.95f, 480f, 726f)
                quadTo(480f, 755.65f, 486.5f, 784.83f)
                quadTo(493f, 814f, 507f, 840f)
                lineTo(140f, 840f)
                close()
                moveTo(327f, 521f)
                lineTo(387f, 521f)
                lineTo(387f, 398f)
                quadTo(387f, 359.22f, 414f, 331.61f)
                quadTo(441f, 304f, 480f, 304f)
                lineTo(480f, 244f)
                quadTo(416f, 244f, 371.5f, 289.24f)
                quadTo(327f, 334.47f, 327f, 398f)
                lineTo(327f, 521f)
                close()
                moveTo(596f, 859.3f)
                quadTo(541f, 804.61f, 541f, 727f)
                quadTo(541f, 648.57f, 595.99f, 593.28f)
                quadTo(650.97f, 538f, 728.99f, 538f)
                quadTo(807f, 538f, 862f, 593.28f)
                quadTo(917f, 648.57f, 917f, 727f)
                quadTo(917f, 804.61f, 862.01f, 859.3f)
                quadTo(807.03f, 914f, 729.01f, 914f)
                quadTo(651f, 914f, 596f, 859.3f)
                close()
                moveTo(655f, 817f)
                lineTo(772f, 700f)
                lineTo(772f, 799f)
                lineTo(802f, 799f)
                lineTo(802f, 649f)
                lineTo(652f, 649f)
                lineTo(652f, 679f)
                lineTo(751f, 679f)
                lineTo(634f, 796f)
                lineTo(655f, 817f)
                close()
            }
        }.build()
        return _SirenOpen!!
    }

@Suppress("ObjectPropertyName")
private var _SirenOpen: ImageVector? = null
