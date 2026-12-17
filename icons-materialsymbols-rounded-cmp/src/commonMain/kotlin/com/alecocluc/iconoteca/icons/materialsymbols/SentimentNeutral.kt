package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SentimentNeutral: ImageVector
    get() {
        if (_SentimentNeutral != null) {
            return _SentimentNeutral!!
        }
        _SentimentNeutral = ImageVector.Builder(
            name = "SentimentNeutral",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(626f, 427f)
                quadTo(648.5f, 427f, 664.25f, 411.5f)
                quadTo(680f, 396f, 680f, 373f)
                quadTo(680f, 350f, 664.25f, 334.5f)
                quadTo(648.5f, 319f, 626f, 319f)
                quadTo(603.5f, 319f, 587.75f, 334.5f)
                quadTo(572f, 350f, 572f, 373f)
                quadTo(572f, 396f, 587.75f, 411.5f)
                quadTo(603.5f, 427f, 626f, 427f)
                close()
                moveTo(334f, 427f)
                quadTo(356.5f, 427f, 372.25f, 411.5f)
                quadTo(388f, 396f, 388f, 373f)
                quadTo(388f, 350f, 372.25f, 334.5f)
                quadTo(356.5f, 319f, 334f, 319f)
                quadTo(311.5f, 319f, 295.75f, 334.5f)
                quadTo(280f, 350f, 280f, 373f)
                quadTo(280f, 396f, 295.75f, 411.5f)
                quadTo(311.5f, 427f, 334f, 427f)
                close()
                moveTo(379f, 621f)
                lineTo(583f, 621f)
                quadTo(593.4f, 621f, 600.2f, 613.88f)
                quadTo(607f, 606.77f, 607f, 595.88f)
                quadTo(607f, 585f, 600.5f, 578.5f)
                quadTo(594f, 572f, 583f, 572f)
                lineTo(378f, 572f)
                quadTo(367.6f, 572f, 360.8f, 578.5f)
                quadTo(354f, 585f, 354f, 595.88f)
                quadTo(354f, 606.77f, 361.08f, 613.88f)
                quadTo(368.17f, 621f, 379f, 621f)
                close()
                moveTo(324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197f, 197f)
                quadTo(251f, 143f, 324f, 111.5f)
                quadTo(397f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 563f, 848.5f, 636f)
                quadTo(817f, 709f, 763f, 763f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                close()
                moveTo(480f, 480f)
                close()
                moveTo(721f, 721f)
                quadTo(820f, 622f, 820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                quadTo(338f, 140f, 239f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 622f, 239f, 721f)
                quadTo(338f, 820f, 480f, 820f)
                quadTo(622f, 820f, 721f, 721f)
                close()
            }
        }.build()
        return _SentimentNeutral!!
    }

@Suppress("ObjectPropertyName")
private var _SentimentNeutral: ImageVector? = null
