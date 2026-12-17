package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Plumbing: ImageVector
    get() {
        if (_Plumbing != null) {
            return _Plumbing!!
        }
        _Plumbing = ImageVector.Builder(
            name = "Plumbing",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(781f, 363f)
                lineTo(650f, 232f)
                lineTo(545f, 338f)
                lineTo(444f, 237f)
                lineTo(571f, 110f)
                quadTo(582f, 99f, 594f, 94.5f)
                quadTo(606f, 90f, 620f, 90f)
                quadTo(634f, 90f, 646.5f, 94.5f)
                quadTo(659f, 99f, 670f, 110f)
                lineTo(774f, 214f)
                quadTo(789f, 229f, 797f, 248f)
                quadTo(805f, 267f, 806f, 287f)
                quadTo(807f, 307f, 801f, 326.5f)
                quadTo(795f, 346f, 781f, 363f)
                close()
                moveTo(238f, 544f)
                quadTo(218f, 524f, 218f, 492.5f)
                quadTo(218f, 461f, 238f, 441f)
                lineTo(329f, 349f)
                lineTo(432f, 452f)
                lineTo(340f, 544f)
                quadTo(318f, 566f, 288f, 565f)
                quadTo(258f, 564f, 238f, 544f)
                close()
                moveTo(174f, 851f)
                quadTo(164f, 841f, 159f, 828f)
                quadTo(154f, 815f, 154f, 801f)
                quadTo(154f, 787f, 159f, 774f)
                quadTo(164f, 761f, 174f, 751f)
                lineTo(474f, 452f)
                lineTo(330f, 307f)
                quadTo(315f, 292f, 315f, 272f)
                quadTo(315f, 252f, 330f, 237f)
                quadTo(345f, 222f, 365.5f, 222f)
                quadTo(386f, 222f, 401f, 237f)
                lineTo(545f, 381f)
                lineTo(602f, 324f)
                lineTo(707f, 431f)
                quadTo(716f, 440f, 716f, 452f)
                quadTo(716f, 464f, 707f, 473f)
                quadTo(694f, 486f, 681.5f, 481.5f)
                quadTo(669f, 477f, 658f, 466f)
                lineTo(273f, 851f)
                quadTo(263f, 861f, 250.5f, 866f)
                quadTo(238f, 871f, 224f, 871f)
                quadTo(210f, 871f, 197f, 866f)
                quadTo(184f, 861f, 174f, 851f)
                close()
            }
        }.build()
        return _Plumbing!!
    }

@Suppress("ObjectPropertyName")
private var _Plumbing: ImageVector? = null
