package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SubtitlesOff: ImageVector
    get() {
        if (_SubtitlesOff != null) {
            return _SubtitlesOff!!
        }
        _SubtitlesOff = ImageVector.Builder(
            name = "SubtitlesOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(291.5f, 481.5f)
                quadTo(300f, 473f, 300f, 460f)
                quadTo(300f, 447f, 291.5f, 438.5f)
                quadTo(283f, 430f, 270f, 430f)
                quadTo(257f, 430f, 248.5f, 438.5f)
                quadTo(240f, 447f, 240f, 460f)
                quadTo(240f, 473f, 248.5f, 481.5f)
                quadTo(257f, 490f, 270f, 490f)
                quadTo(283f, 490f, 291.5f, 481.5f)
                close()
                moveTo(880f, 220f)
                lineTo(880f, 721f)
                quadTo(880f, 741f, 861.5f, 749f)
                quadTo(843f, 757f, 829f, 743f)
                lineTo(577f, 490f)
                lineTo(690f, 490f)
                quadTo(703f, 490f, 711.5f, 481.5f)
                quadTo(720f, 473f, 720f, 460f)
                quadTo(720f, 447f, 711.5f, 438.5f)
                quadTo(703f, 430f, 690f, 430f)
                lineTo(517f, 430f)
                lineTo(299f, 211f)
                quadTo(285f, 197f, 292.5f, 178.5f)
                quadTo(300f, 160f, 320f, 160f)
                lineTo(820f, 160f)
                quadTo(843f, 160f, 861.5f, 178.5f)
                quadTo(880f, 197f, 880f, 220f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782.5f)
                quadTo(80f, 765f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(162f, 160f)
                lineTo(480f, 479f)
                lineTo(396f, 479f)
                lineTo(62f, 144f)
                quadTo(54f, 135f, 53.5f, 123f)
                quadTo(53f, 111f, 62f, 102f)
                quadTo(71f, 93f, 83f, 93f)
                quadTo(95f, 93f, 104f, 102f)
                lineTo(856f, 855f)
                quadTo(865f, 864f, 865f, 876f)
                quadTo(865f, 888f, 856f, 897f)
                quadTo(847f, 906f, 835f, 906f)
                quadTo(823f, 906f, 814f, 897f)
                lineTo(717f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(468f, 550f)
                lineTo(270f, 550f)
                quadTo(257f, 550f, 248.5f, 558.5f)
                quadTo(240f, 567f, 240f, 580f)
                quadTo(240f, 593f, 248.5f, 601.5f)
                quadTo(257f, 610f, 270f, 610f)
                lineTo(529f, 610f)
                lineTo(468f, 550f)
                close()
            }
        }.build()
        return _SubtitlesOff!!
    }

@Suppress("ObjectPropertyName")
private var _SubtitlesOff: ImageVector? = null
