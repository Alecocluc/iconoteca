package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Person2: ImageVector
    get() {
        if (_Person2 != null) {
            return _Person2!!
        }
        _Person2 = ImageVector.Builder(
            name = "Person2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(369f, 480f)
                quadTo(342f, 480f, 323.5f, 459.5f)
                quadTo(305f, 439f, 309f, 412f)
                lineTo(325f, 292f)
                quadTo(333f, 235f, 377f, 197.5f)
                quadTo(421f, 160f, 480f, 160f)
                quadTo(539f, 160f, 583f, 197.5f)
                quadTo(627f, 235f, 635f, 292f)
                lineTo(651f, 412f)
                quadTo(655f, 439f, 636.5f, 459.5f)
                quadTo(618f, 480f, 591f, 480f)
                lineTo(369f, 480f)
                close()
                moveTo(368f, 420f)
                lineTo(592f, 420f)
                lineTo(576f, 301f)
                quadTo(571f, 266f, 543.5f, 243f)
                quadTo(516f, 220f, 480f, 220f)
                quadTo(444f, 220f, 416.5f, 243f)
                quadTo(389f, 266f, 384f, 301f)
                lineTo(368f, 420f)
                close()
                moveTo(480f, 420f)
                close()
                moveTo(160f, 740f)
                lineTo(160f, 706f)
                quadTo(160f, 668f, 179f, 641f)
                quadTo(198f, 614f, 228f, 600f)
                quadTo(295f, 570f, 356.5f, 555f)
                quadTo(418f, 540f, 480f, 540f)
                quadTo(542f, 540f, 603f, 555.5f)
                quadTo(664f, 571f, 731f, 600f)
                quadTo(762f, 614f, 781f, 641f)
                quadTo(800f, 668f, 800f, 706f)
                lineTo(800f, 740f)
                quadTo(800f, 765f, 782.5f, 782.5f)
                quadTo(765f, 800f, 740f, 800f)
                lineTo(220f, 800f)
                quadTo(195f, 800f, 177.5f, 782.5f)
                quadTo(160f, 765f, 160f, 740f)
                close()
                moveTo(220f, 740f)
                lineTo(740f, 740f)
                lineTo(740f, 706f)
                quadTo(740f, 690f, 730.5f, 675.5f)
                quadTo(721f, 661f, 707f, 654f)
                quadTo(643f, 623f, 590f, 611.5f)
                quadTo(537f, 600f, 480f, 600f)
                quadTo(423f, 600f, 369f, 611.5f)
                quadTo(315f, 623f, 252f, 654f)
                quadTo(238f, 661f, 229f, 675.5f)
                quadTo(220f, 690f, 220f, 706f)
                lineTo(220f, 740f)
                close()
                moveTo(480f, 740f)
                close()
            }
        }.build()
        return _Person2!!
    }

@Suppress("ObjectPropertyName")
private var _Person2: ImageVector? = null
