package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SocialLeaderboard: ImageVector
    get() {
        if (_SocialLeaderboard != null) {
            return _SocialLeaderboard!!
        }
        _SocialLeaderboard = ImageVector.Builder(
            name = "SocialLeaderboard",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(299f, 840f)
                quadTo(208f, 840f, 144f, 776f)
                quadTo(80f, 712f, 80f, 621f)
                quadTo(80f, 535f, 137.5f, 472.5f)
                quadTo(195f, 410f, 281f, 403f)
                lineTo(120f, 80f)
                lineTo(400f, 80f)
                lineTo(480f, 240f)
                lineTo(560f, 80f)
                lineTo(840f, 80f)
                lineTo(680f, 401f)
                quadTo(765f, 409f, 822.5f, 471.5f)
                quadTo(880f, 534f, 880f, 620f)
                quadTo(880f, 712f, 816f, 776f)
                quadTo(752f, 840f, 660f, 840f)
                quadTo(651f, 840f, 641.5f, 839.5f)
                quadTo(632f, 839f, 623f, 837f)
                quadTo(682f, 806f, 711f, 746.5f)
                quadTo(740f, 687f, 740f, 620f)
                quadTo(740f, 511f, 664.5f, 435.5f)
                quadTo(589f, 360f, 480f, 360f)
                quadTo(371f, 360f, 295.5f, 435.5f)
                quadTo(220f, 511f, 220f, 620f)
                quadTo(220f, 686f, 250f, 744f)
                quadTo(280f, 802f, 336f, 837f)
                quadTo(327f, 839f, 317.5f, 839.5f)
                quadTo(308f, 840f, 299f, 840f)
                close()
                moveTo(338.5f, 761.5f)
                quadTo(280f, 703f, 280f, 620f)
                quadTo(280f, 537f, 338.5f, 478.5f)
                quadTo(397f, 420f, 480f, 420f)
                quadTo(563f, 420f, 621.5f, 478.5f)
                quadTo(680f, 537f, 680f, 620f)
                quadTo(680f, 703f, 621.5f, 761.5f)
                quadTo(563f, 820f, 480f, 820f)
                quadTo(397f, 820f, 338.5f, 761.5f)
                close()
                moveTo(406f, 730f)
                lineTo(480f, 674f)
                lineTo(554f, 730f)
                lineTo(526f, 639f)
                lineTo(600f, 586f)
                lineTo(509f, 586f)
                lineTo(480f, 490f)
                lineTo(451f, 586f)
                lineTo(360f, 586f)
                lineTo(434f, 639f)
                lineTo(406f, 730f)
                close()
            }
        }.build()
        return _SocialLeaderboard!!
    }

@Suppress("ObjectPropertyName")
private var _SocialLeaderboard: ImageVector? = null
