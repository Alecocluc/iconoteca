package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.RateReview: ImageVector
    get() {
        if (_RateReview != null) {
            return _RateReview!!
        }
        _RateReview = ImageVector.Builder(
            name = "RateReview",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(270f, 560f)
                lineTo(351f, 560f)
                quadTo(357f, 560f, 362f, 558f)
                quadTo(367f, 556f, 372f, 551f)
                lineTo(562f, 360f)
                quadTo(571f, 351f, 575.5f, 339.5f)
                quadTo(580f, 328f, 580f, 317f)
                quadTo(580f, 306f, 576f, 295f)
                quadTo(572f, 284f, 563f, 275f)
                lineTo(526f, 238f)
                quadTo(517f, 229f, 506f, 224.5f)
                quadTo(495f, 220f, 483f, 220f)
                quadTo(472f, 220f, 461f, 224f)
                quadTo(450f, 228f, 441f, 237f)
                lineTo(249f, 428f)
                quadTo(244f, 433f, 242f, 438f)
                quadTo(240f, 443f, 240f, 449f)
                lineTo(240f, 530f)
                quadTo(240f, 543f, 248.5f, 551.5f)
                quadTo(257f, 560f, 270f, 560f)
                close()
                moveTo(520f, 317f)
                lineTo(483f, 356f)
                lineTo(445f, 318f)
                lineTo(483f, 280f)
                lineTo(520f, 317f)
                close()
                moveTo(435f, 560f)
                lineTo(690f, 560f)
                quadTo(703f, 560f, 711.5f, 551.5f)
                quadTo(720f, 543f, 720f, 530f)
                quadTo(720f, 517f, 711.5f, 508.5f)
                quadTo(703f, 500f, 690f, 500f)
                lineTo(495f, 500f)
                lineTo(435f, 560f)
                close()
                moveTo(240f, 720f)
                lineTo(131f, 829f)
                quadTo(117f, 843f, 98.5f, 835.5f)
                quadTo(80f, 828f, 80f, 808f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(240f, 720f)
                close()
            }
        }.build()
        return _RateReview!!
    }

@Suppress("ObjectPropertyName")
private var _RateReview: ImageVector? = null
