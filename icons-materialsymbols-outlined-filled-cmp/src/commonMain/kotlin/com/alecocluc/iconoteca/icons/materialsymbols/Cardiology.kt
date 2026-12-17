package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Cardiology: ImageVector
    get() {
        if (_Cardiology != null) {
            return _Cardiology!!
        }
        _Cardiology = ImageVector.Builder(
            name = "Cardiology",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(431f, 532f)
                lineTo(384f, 463f)
                quadTo(379f, 457f, 373.5f, 453.5f)
                quadTo(368f, 450f, 360f, 450f)
                lineTo(109f, 450f)
                quadTo(93f, 418f, 86.5f, 389.5f)
                quadTo(80f, 361f, 80f, 331f)
                quadTo(80f, 241f, 140.5f, 180.5f)
                quadTo(201f, 120f, 290f, 120f)
                quadTo(347f, 120f, 395.5f, 147f)
                quadTo(444f, 174f, 480f, 225f)
                quadTo(522f, 171f, 569f, 145.5f)
                quadTo(616f, 120f, 670f, 120f)
                quadTo(759f, 120f, 819.5f, 180.5f)
                quadTo(880f, 241f, 880f, 331f)
                quadTo(880f, 361f, 873.5f, 389.5f)
                quadTo(867f, 418f, 851f, 450f)
                lineTo(617f, 450f)
                lineTo(545f, 344f)
                quadTo(540f, 337f, 533f, 334f)
                quadTo(526f, 331f, 518f, 331f)
                quadTo(509f, 331f, 501.5f, 336.5f)
                quadTo(494f, 342f, 491f, 351f)
                lineTo(431f, 532f)
                close()
                moveTo(480f, 853f)
                lineTo(439f, 816f)
                quadTo(327f, 713f, 256f, 640f)
                quadTo(185f, 567f, 145f, 510f)
                lineTo(342f, 510f)
                lineTo(414f, 617f)
                quadTo(419f, 624f, 426.5f, 627f)
                quadTo(434f, 630f, 442f, 630f)
                quadTo(451f, 630f, 458f, 624.5f)
                quadTo(465f, 619f, 468f, 610f)
                lineTo(529f, 429f)
                lineTo(575f, 497f)
                quadTo(580f, 503f, 586f, 506.5f)
                quadTo(592f, 510f, 600f, 510f)
                lineTo(815f, 510f)
                quadTo(775f, 567f, 704f, 640f)
                quadTo(633f, 713f, 521f, 816f)
                lineTo(480f, 853f)
                close()
            }
        }.build()
        return _Cardiology!!
    }

@Suppress("ObjectPropertyName")
private var _Cardiology: ImageVector? = null
