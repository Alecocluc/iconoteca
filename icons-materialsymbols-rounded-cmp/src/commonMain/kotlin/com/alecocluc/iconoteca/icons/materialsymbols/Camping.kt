package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Camping: ImageVector
    get() {
        if (_Camping != null) {
            return _Camping!!
        }
        _Camping = ImageVector.Builder(
            name = "Camping",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 850f)
                lineTo(80f, 717f)
                quadTo(80f, 707f, 83f, 698f)
                quadTo(86f, 689f, 92f, 681f)
                lineTo(443f, 206f)
                lineTo(394f, 140f)
                quadTo(390f, 135f, 389f, 129.5f)
                quadTo(388f, 124f, 388.5f, 118.5f)
                quadTo(389f, 113f, 392f, 108f)
                quadTo(395f, 103f, 400f, 99f)
                quadTo(410f, 91f, 422f, 93f)
                quadTo(434f, 95f, 442f, 105f)
                lineTo(480f, 156f)
                lineTo(518f, 105f)
                quadTo(526f, 95f, 538f, 93f)
                quadTo(550f, 91f, 560f, 99f)
                quadTo(570f, 107f, 572f, 119f)
                quadTo(574f, 131f, 566f, 141f)
                lineTo(518f, 206f)
                lineTo(868f, 681f)
                quadTo(874f, 689f, 877f, 698f)
                quadTo(880f, 707f, 880f, 717f)
                lineTo(880f, 850f)
                quadTo(880f, 863f, 871.5f, 871.5f)
                quadTo(863f, 880f, 850f, 880f)
                lineTo(110f, 880f)
                quadTo(97f, 880f, 88.5f, 871.5f)
                quadTo(80f, 863f, 80f, 850f)
                close()
                moveTo(480f, 257f)
                lineTo(140f, 717f)
                lineTo(140f, 820f)
                lineTo(285f, 820f)
                lineTo(456f, 581f)
                quadTo(465f, 568f, 480f, 568f)
                quadTo(495f, 568f, 504f, 581f)
                lineTo(675f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 717f)
                lineTo(480f, 257f)
                close()
                moveTo(359f, 820f)
                lineTo(601f, 820f)
                lineTo(480f, 650f)
                lineTo(359f, 820f)
                close()
                moveTo(505f, 581f)
                lineTo(675f, 820f)
                lineTo(504f, 581f)
                quadTo(495f, 568f, 480f, 568f)
                quadTo(465f, 568f, 456f, 581f)
                lineTo(285f, 820f)
                lineTo(456f, 581f)
                quadTo(465f, 568f, 480.5f, 568f)
                quadTo(496f, 568f, 505f, 581f)
                close()
            }
        }.build()
        return _Camping!!
    }

@Suppress("ObjectPropertyName")
private var _Camping: ImageVector? = null
