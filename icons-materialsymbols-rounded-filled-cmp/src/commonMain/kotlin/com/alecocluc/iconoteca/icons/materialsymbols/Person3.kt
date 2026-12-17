package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Person3: ImageVector
    get() {
        if (_Person3 != null) {
            return _Person3!!
        }
        _Person3 = ImageVector.Builder(
            name = "Person3",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(400f, 560f)
                quadTo(350f, 560f, 315f, 525f)
                quadTo(280f, 490f, 280f, 440f)
                quadTo(280f, 418f, 287f, 398.5f)
                quadTo(294f, 379f, 308f, 363f)
                quadTo(304f, 353f, 302f, 342f)
                quadTo(300f, 331f, 300f, 320f)
                quadTo(300f, 282f, 320.5f, 252.5f)
                quadTo(341f, 223f, 374f, 209f)
                quadTo(394f, 186f, 421f, 173f)
                quadTo(448f, 160f, 480f, 160f)
                quadTo(512f, 160f, 539f, 173f)
                quadTo(566f, 186f, 586f, 209f)
                quadTo(619f, 223f, 639.5f, 252.5f)
                quadTo(660f, 282f, 660f, 320f)
                quadTo(660f, 331f, 658f, 342f)
                quadTo(656f, 353f, 652f, 363f)
                quadTo(666f, 379f, 673f, 398.5f)
                quadTo(680f, 418f, 680f, 440f)
                quadTo(680f, 490f, 645f, 525f)
                quadTo(610f, 560f, 560f, 560f)
                lineTo(400f, 560f)
                close()
                moveTo(160f, 820f)
                lineTo(160f, 786f)
                quadTo(160f, 748f, 179f, 721f)
                quadTo(198f, 694f, 228f, 680f)
                quadTo(295f, 650f, 356.5f, 635f)
                quadTo(418f, 620f, 480f, 620f)
                quadTo(542f, 620f, 603f, 635.5f)
                quadTo(664f, 651f, 731f, 680f)
                quadTo(762f, 694f, 781f, 721f)
                quadTo(800f, 748f, 800f, 786f)
                lineTo(800f, 820f)
                quadTo(800f, 845f, 782.5f, 862.5f)
                quadTo(765f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                quadTo(195f, 880f, 177.5f, 862.5f)
                quadTo(160f, 845f, 160f, 820f)
                close()
            }
        }.build()
        return _Person3!!
    }

@Suppress("ObjectPropertyName")
private var _Person3: ImageVector? = null
