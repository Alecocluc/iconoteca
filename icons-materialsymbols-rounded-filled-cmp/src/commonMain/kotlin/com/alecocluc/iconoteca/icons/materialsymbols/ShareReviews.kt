package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ShareReviews: ImageVector
    get() {
        if (_ShareReviews != null) {
            return _ShareReviews!!
        }
        _ShareReviews = ImageVector.Builder(
            name = "ShareReviews",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(580f, 590f)
                quadTo(609f, 590f, 629.5f, 569.5f)
                quadTo(650f, 549f, 650f, 520f)
                quadTo(650f, 491f, 629.5f, 470.5f)
                quadTo(609f, 450f, 580f, 450f)
                quadTo(565f, 450f, 552f, 455.5f)
                quadTo(539f, 461f, 529f, 472f)
                lineTo(409f, 412f)
                quadTo(410f, 409f, 410f, 406f)
                lineTo(410f, 394f)
                quadTo(410f, 391f, 409f, 388f)
                lineTo(529f, 328f)
                quadTo(539f, 339f, 552f, 344.5f)
                quadTo(565f, 350f, 580f, 350f)
                quadTo(609f, 350f, 629.5f, 329.5f)
                quadTo(650f, 309f, 650f, 280f)
                quadTo(650f, 251f, 629.5f, 230.5f)
                quadTo(609f, 210f, 580f, 210f)
                quadTo(551f, 210f, 530.5f, 230.5f)
                quadTo(510f, 251f, 510f, 280f)
                lineTo(510f, 286f)
                quadTo(510f, 289f, 511f, 292f)
                lineTo(391f, 352f)
                quadTo(381f, 341f, 368f, 335.5f)
                quadTo(355f, 330f, 340f, 330f)
                quadTo(311f, 330f, 290.5f, 350.5f)
                quadTo(270f, 371f, 270f, 400f)
                quadTo(270f, 429f, 290.5f, 449.5f)
                quadTo(311f, 470f, 340f, 470f)
                quadTo(355f, 470f, 368f, 464.5f)
                quadTo(381f, 459f, 391f, 448f)
                lineTo(511f, 508f)
                quadTo(510f, 511f, 510f, 514f)
                lineTo(510f, 520f)
                quadTo(510f, 549f, 530.5f, 569.5f)
                quadTo(551f, 590f, 580f, 590f)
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
        return _ShareReviews!!
    }

@Suppress("ObjectPropertyName")
private var _ShareReviews: ImageVector? = null
