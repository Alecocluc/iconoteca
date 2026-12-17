package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BusinessMessages: ImageVector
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
                quadTo(77f, 204f, 75.5f, 199.49f)
                quadTo(74f, 194.97f, 74f, 190.11f)
                quadTo(74f, 179f, 82.25f, 169.5f)
                quadTo(90.5f, 160f, 104f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(240f, 800f)
                close()
                moveTo(169f, 220f)
                lineTo(240f, 304f)
                lineTo(240f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(169f, 220f)
                close()
                moveTo(506f, 587f)
                lineTo(685f, 587f)
                quadTo(697.75f, 587f, 706.38f, 578.32f)
                quadTo(715f, 569.65f, 715f, 556.82f)
                quadTo(715f, 544f, 706.38f, 535.5f)
                quadTo(697.75f, 527f, 685f, 527f)
                lineTo(433f, 527f)
                quadTo(413.31f, 527f, 405.66f, 545.5f)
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
                quadTo(377.25f, 373f, 368.63f, 381.68f)
                quadTo(360f, 390.35f, 360f, 403.18f)
                quadTo(360f, 416f, 368.63f, 424.5f)
                quadTo(377.25f, 433f, 390f, 433f)
                lineTo(641f, 433f)
                quadTo(660.69f, 433f, 668.34f, 414.5f)
                quadTo(676f, 396f, 662f, 382f)
                lineTo(569f, 290f)
                quadTo(560.93f, 282f, 548.47f, 282f)
                quadTo(536f, 282f, 527f, 290.5f)
                quadTo(518f, 299f, 518.5f, 311.5f)
                quadTo(519f, 324f, 528f, 333f)
                lineTo(569f, 373f)
                close()
                moveTo(495f, 480f)
                close()
            }
        }.build()
        return _BusinessMessages!!
    }

@Suppress("ObjectPropertyName")
private var _BusinessMessages: ImageVector? = null
