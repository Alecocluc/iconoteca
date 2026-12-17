package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.GameButtonZl: ImageVector
    get() {
        if (_GameButtonZl != null) {
            return _GameButtonZl!!
        }
        _GameButtonZl = ImageVector.Builder(
            name = "GameButtonZl",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 621f)
                lineTo(453f, 621f)
                lineTo(453f, 575f)
                lineTo(319f, 575f)
                lineTo(450f, 380f)
                lineTo(450f, 340f)
                lineTo(261f, 340f)
                lineTo(261f, 386f)
                lineTo(390f, 386f)
                lineTo(260f, 581f)
                lineTo(260f, 621f)
                close()
                moveTo(880f, 160f)
                lineTo(880f, 646f)
                quadTo(880f, 711f, 835.06f, 755.5f)
                quadTo(790.11f, 800f, 727f, 800f)
                lineTo(233f, 800f)
                quadTo(168.93f, 800f, 124.47f, 755.5f)
                quadTo(80f, 711f, 80f, 646f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                close()
                moveTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 646f)
                quadTo(140f, 685f, 167f, 712.5f)
                quadTo(194f, 740f, 233f, 740f)
                lineTo(727f, 740f)
                quadTo(765.36f, 740f, 792.68f, 712.5f)
                quadTo(820f, 685f, 820f, 646f)
                lineTo(820f, 220f)
                close()
                moveTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(820f, 220f)
                close()
                moveTo(527f, 621f)
                lineTo(700f, 621f)
                lineTo(700f, 575f)
                lineTo(577f, 575f)
                lineTo(577f, 340f)
                lineTo(527f, 340f)
                lineTo(527f, 621f)
                close()
            }
        }.build()
        return _GameButtonZl!!
    }

@Suppress("ObjectPropertyName")
private var _GameButtonZl: ImageVector? = null
