package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SentimentContent: ImageVector
    get() {
        if (_SentimentContent != null) {
            return _SentimentContent!!
        }
        _SentimentContent = ImageVector.Builder(
            name = "SentimentContent",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 620f)
                lineTo(600f, 620f)
                lineTo(600f, 560f)
                lineTo(360f, 560f)
                lineTo(360f, 620f)
                close()
                moveTo(340f, 340f)
                quadTo(308f, 340f, 280.5f, 358f)
                quadTo(253f, 376f, 235f, 404f)
                lineTo(285f, 437f)
                quadTo(295f, 422f, 309f, 411.5f)
                quadTo(323f, 401f, 340f, 401f)
                quadTo(357f, 401f, 371f, 411.5f)
                quadTo(385f, 422f, 395f, 436f)
                lineTo(445f, 403f)
                quadTo(427f, 376f, 399.5f, 358f)
                quadTo(372f, 340f, 340f, 340f)
                close()
                moveTo(620f, 340f)
                quadTo(588f, 340f, 560.5f, 358f)
                quadTo(533f, 376f, 515f, 404f)
                lineTo(565f, 437f)
                quadTo(575f, 423f, 589f, 412.5f)
                quadTo(603f, 402f, 620f, 402f)
                quadTo(637f, 402f, 651.5f, 412f)
                quadTo(666f, 422f, 675f, 437f)
                lineTo(725f, 404f)
                quadTo(707f, 376f, 679.5f, 358f)
                quadTo(652f, 340f, 620f, 340f)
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
        return _SentimentContent!!
    }

@Suppress("ObjectPropertyName")
private var _SentimentContent: ImageVector? = null
