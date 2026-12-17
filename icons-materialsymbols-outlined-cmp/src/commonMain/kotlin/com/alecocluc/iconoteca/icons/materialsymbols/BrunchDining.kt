package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BrunchDining: ImageVector
    get() {
        if (_BrunchDining != null) {
            return _BrunchDining!!
        }
        _BrunchDining = ImageVector.Builder(
            name = "BrunchDining",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(110f, 880f)
                quadTo(95f, 880f, 87.5f, 872.5f)
                quadTo(80f, 865f, 80f, 850f)
                lineTo(80f, 800f)
                lineTo(650f, 800f)
                lineTo(650f, 850f)
                quadTo(650f, 865f, 642.5f, 872.5f)
                quadTo(635f, 880f, 620f, 880f)
                lineTo(110f, 880f)
                close()
                moveTo(80f, 736f)
                lineTo(80f, 686f)
                quadTo(80f, 671f, 87.5f, 663.5f)
                quadTo(95f, 656f, 110f, 656f)
                lineTo(292f, 656f)
                lineTo(292f, 583f)
                lineTo(438f, 583f)
                lineTo(438f, 656f)
                lineTo(620f, 656f)
                quadTo(635f, 656f, 642.5f, 663.5f)
                quadTo(650f, 671f, 650f, 686f)
                lineTo(650f, 736f)
                lineTo(80f, 736f)
                close()
                moveTo(744f, 880f)
                lineTo(744f, 616f)
                quadTo(713f, 590f, 690.5f, 547f)
                quadTo(668f, 504f, 668f, 450f)
                lineTo(668f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 450f)
                quadTo(880f, 504f, 857.5f, 547f)
                quadTo(835f, 590f, 804f, 616f)
                lineTo(804f, 820f)
                lineTo(880f, 820f)
                lineTo(880f, 880f)
                lineTo(744f, 880f)
                close()
                moveTo(728f, 319f)
                lineTo(820f, 319f)
                lineTo(820f, 140f)
                lineTo(728f, 140f)
                lineTo(728f, 319f)
                close()
                moveTo(774f, 563f)
                quadTo(797f, 543f, 808.5f, 512.5f)
                quadTo(820f, 482f, 820f, 450f)
                lineTo(820f, 379f)
                lineTo(728f, 379f)
                lineTo(728f, 450f)
                quadTo(728f, 482f, 739.5f, 512.5f)
                quadTo(751f, 543f, 774f, 563f)
                close()
                moveTo(774f, 563f)
                close()
            }
        }.build()
        return _BrunchDining!!
    }

@Suppress("ObjectPropertyName")
private var _BrunchDining: ImageVector? = null
