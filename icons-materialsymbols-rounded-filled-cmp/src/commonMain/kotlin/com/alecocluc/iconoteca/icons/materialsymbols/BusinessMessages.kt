package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BusinessMessages: ImageVector
    get() {
        if (_BusinessMessages != null) {
            return _BusinessMessages!!
        }
        _BusinessMessages = ImageVector.Builder(
            name = "BusinessMessages",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 800f)
                quadTo(216f, 800f, 198f, 782f)
                quadTo(180f, 764f, 180f, 740f)
                lineTo(180f, 327f)
                lineTo(81f, 209f)
                quadTo(77f, 204f, 75.5f, 199.5f)
                quadTo(74f, 195f, 74f, 190f)
                quadTo(74f, 179f, 82f, 169.5f)
                quadTo(90f, 160f, 104f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(240f, 800f)
                close()
                moveTo(506f, 587f)
                lineTo(685f, 587f)
                quadTo(698f, 587f, 706.5f, 578.5f)
                quadTo(715f, 570f, 715f, 557f)
                quadTo(715f, 544f, 706.5f, 535.5f)
                quadTo(698f, 527f, 685f, 527f)
                lineTo(433f, 527f)
                quadTo(413f, 527f, 405.5f, 545.5f)
                quadTo(398f, 564f, 412f, 578f)
                lineTo(506f, 670f)
                quadTo(515f, 678f, 527f, 678.5f)
                quadTo(539f, 679f, 548f, 670f)
                quadTo(557f, 661f, 556.5f, 648.5f)
                quadTo(556f, 636f, 547f, 627f)
                lineTo(506f, 587f)
                close()
                moveTo(569f, 373f)
                lineTo(390f, 373f)
                quadTo(377f, 373f, 368.5f, 381.5f)
                quadTo(360f, 390f, 360f, 403f)
                quadTo(360f, 416f, 368.5f, 424.5f)
                quadTo(377f, 433f, 390f, 433f)
                lineTo(641f, 433f)
                quadTo(661f, 433f, 668.5f, 414.5f)
                quadTo(676f, 396f, 662f, 382f)
                lineTo(569f, 290f)
                quadTo(561f, 282f, 548.5f, 282f)
                quadTo(536f, 282f, 527f, 290f)
                quadTo(518f, 299f, 518.5f, 311.5f)
                quadTo(519f, 324f, 528f, 333f)
                lineTo(569f, 373f)
                close()
            }
        }.build()
        return _BusinessMessages!!
    }

@Suppress("ObjectPropertyName")
private var _BusinessMessages: ImageVector? = null
