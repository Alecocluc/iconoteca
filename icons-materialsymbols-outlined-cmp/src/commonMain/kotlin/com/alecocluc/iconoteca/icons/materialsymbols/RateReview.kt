package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.RateReview: ImageVector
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
                moveTo(240f, 560f)
                lineTo(363f, 560f)
                lineTo(562.08f, 360f)
                quadTo(571.04f, 351f, 575.52f, 339.5f)
                quadTo(580f, 328f, 580f, 317f)
                quadTo(580f, 306f, 576f, 295f)
                quadTo(572f, 284f, 563f, 275f)
                lineTo(526.2f, 237.81f)
                quadTo(517f, 229f, 506f, 224.5f)
                quadTo(495f, 220f, 483f, 220f)
                quadTo(472f, 220f, 461f, 224f)
                quadTo(450f, 228f, 440.96f, 237f)
                lineTo(240f, 437f)
                lineTo(240f, 560f)
                close()
                moveTo(520f, 317f)
                lineTo(483f, 280f)
                lineTo(520f, 317f)
                close()
                moveTo(300f, 500f)
                lineTo(300f, 462f)
                lineTo(402f, 361f)
                lineTo(421f, 379f)
                lineTo(439f, 398f)
                lineTo(338f, 500f)
                lineTo(300f, 500f)
                close()
                moveTo(421f, 379f)
                lineTo(439f, 398f)
                lineTo(402f, 361f)
                lineTo(421f, 379f)
                close()
                moveTo(435f, 560f)
                lineTo(720f, 560f)
                lineTo(720f, 500f)
                lineTo(495f, 500f)
                lineTo(435f, 560f)
                close()
                moveTo(80f, 880f)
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
                lineTo(80f, 880f)
                close()
                moveTo(214f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 740f)
                lineTo(214f, 660f)
                close()
                moveTo(140f, 660f)
                lineTo(140f, 140f)
                lineTo(140f, 660f)
                close()
            }
        }.build()
        return _RateReview!!
    }

@Suppress("ObjectPropertyName")
private var _RateReview: ImageVector? = null
