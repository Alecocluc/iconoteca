package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.BrunchDining: ImageVector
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
                moveTo(80f, 880f)
                lineTo(80f, 800f)
                lineTo(650f, 800f)
                lineTo(650f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(80f, 736f)
                lineTo(80f, 656f)
                lineTo(292f, 656f)
                lineTo(292f, 583f)
                lineTo(438f, 583f)
                lineTo(438f, 656f)
                lineTo(650f, 656f)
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
                quadTo(797f, 543f, 808.5f, 512.75f)
                quadTo(820f, 482.49f, 820f, 450f)
                lineTo(820f, 379f)
                lineTo(728f, 379f)
                lineTo(728f, 450f)
                quadTo(728f, 482.49f, 739.5f, 512.75f)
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
