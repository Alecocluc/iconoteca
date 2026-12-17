package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.PersonalBag: ImageVector
    get() {
        if (_PersonalBag != null) {
            return _PersonalBag!!
        }
        _PersonalBag = ImageVector.Builder(
            name = "PersonalBag",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 880f)
                lineTo(200f, 470f)
                quadTo(200f, 382f, 249f, 311.5f)
                quadTo(298f, 241f, 375f, 209f)
                lineTo(375f, 190f)
                quadTo(375f, 146f, 405.5f, 113f)
                quadTo(436f, 80f, 480f, 80f)
                quadTo(524f, 80f, 554.5f, 113f)
                quadTo(585f, 146f, 585f, 190f)
                lineTo(585f, 209f)
                quadTo(662f, 241f, 711f, 311.5f)
                quadTo(760f, 382f, 760f, 470f)
                lineTo(760f, 880f)
                lineTo(200f, 880f)
                close()
                moveTo(260f, 820f)
                lineTo(700f, 820f)
                lineTo(700f, 470f)
                quadTo(700f, 379f, 635.5f, 314.5f)
                quadTo(571f, 250f, 480f, 250f)
                quadTo(389f, 250f, 324.5f, 314.5f)
                quadTo(260f, 379f, 260f, 470f)
                lineTo(260f, 820f)
                close()
                moveTo(290f, 540f)
                lineTo(610f, 540f)
                lineTo(610f, 630f)
                lineTo(670f, 630f)
                lineTo(670f, 480f)
                lineTo(290f, 480f)
                lineTo(290f, 540f)
                close()
                moveTo(435f, 192f)
                quadTo(440f, 191f, 455.5f, 190.5f)
                quadTo(471f, 190f, 480f, 190f)
                quadTo(489f, 190f, 504.5f, 190.5f)
                quadTo(520f, 191f, 525f, 192f)
                lineTo(525f, 190f)
                quadTo(525f, 170f, 512.5f, 155f)
                quadTo(500f, 140f, 480f, 140f)
                quadTo(460f, 140f, 447.5f, 155f)
                quadTo(435f, 170f, 435f, 190f)
                lineTo(435f, 192f)
                close()
                moveTo(260f, 820f)
                lineTo(700f, 820f)
                lineTo(260f, 820f)
                close()
            }
        }.build()
        return _PersonalBag!!
    }

@Suppress("ObjectPropertyName")
private var _PersonalBag: ImageVector? = null
