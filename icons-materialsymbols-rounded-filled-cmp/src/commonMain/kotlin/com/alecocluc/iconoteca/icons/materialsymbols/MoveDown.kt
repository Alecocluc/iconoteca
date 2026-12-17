package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MoveDown: ImageVector
    get() {
        if (_MoveDown != null) {
            return _MoveDown!!
        }
        _MoveDown = ImageVector.Builder(
            name = "MoveDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 440f)
                quadTo(100f, 531f, 167f, 592.5f)
                quadTo(234f, 654f, 326f, 652f)
                lineTo(258f, 584f)
                quadTo(249f, 575f, 249f, 563f)
                quadTo(249f, 551f, 258f, 542f)
                quadTo(267f, 533f, 279.5f, 533f)
                quadTo(292f, 533f, 301f, 542f)
                lineTo(419f, 659f)
                quadTo(428f, 668f, 428f, 680f)
                quadTo(428f, 692f, 419f, 701f)
                lineTo(301f, 819f)
                quadTo(292f, 828f, 280f, 827.5f)
                quadTo(268f, 827f, 259f, 818f)
                quadTo(250f, 809f, 250f, 796.5f)
                quadTo(250f, 784f, 259f, 775f)
                lineTo(323f, 711f)
                quadTo(207f, 717f, 123.5f, 637.5f)
                quadTo(40f, 558f, 40f, 440f)
                quadTo(40f, 323f, 121.5f, 241.5f)
                quadTo(203f, 160f, 320f, 160f)
                lineTo(410f, 160f)
                quadTo(423f, 160f, 431.5f, 168.5f)
                quadTo(440f, 177f, 440f, 190f)
                quadTo(440f, 203f, 431.5f, 211.5f)
                quadTo(423f, 220f, 410f, 220f)
                lineTo(320f, 220f)
                quadTo(228f, 220f, 164f, 284f)
                quadTo(100f, 348f, 100f, 440f)
                close()
                moveTo(550f, 800f)
                quadTo(537f, 800f, 528.5f, 791.5f)
                quadTo(520f, 783f, 520f, 770f)
                lineTo(520f, 550f)
                quadTo(520f, 537f, 528.5f, 528.5f)
                quadTo(537f, 520f, 550f, 520f)
                lineTo(850f, 520f)
                quadTo(863f, 520f, 871.5f, 528.5f)
                quadTo(880f, 537f, 880f, 550f)
                lineTo(880f, 770f)
                quadTo(880f, 783f, 871.5f, 791.5f)
                quadTo(863f, 800f, 850f, 800f)
                lineTo(550f, 800f)
                close()
                moveTo(550f, 440f)
                quadTo(537f, 440f, 528.5f, 431.5f)
                quadTo(520f, 423f, 520f, 410f)
                lineTo(520f, 190f)
                quadTo(520f, 177f, 528.5f, 168.5f)
                quadTo(537f, 160f, 550f, 160f)
                lineTo(850f, 160f)
                quadTo(863f, 160f, 871.5f, 168.5f)
                quadTo(880f, 177f, 880f, 190f)
                lineTo(880f, 410f)
                quadTo(880f, 423f, 871.5f, 431.5f)
                quadTo(863f, 440f, 850f, 440f)
                lineTo(550f, 440f)
                close()
                moveTo(580f, 380f)
                lineTo(820f, 380f)
                lineTo(820f, 220f)
                lineTo(580f, 220f)
                lineTo(580f, 380f)
                close()
            }
        }.build()
        return _MoveDown!!
    }

@Suppress("ObjectPropertyName")
private var _MoveDown: ImageVector? = null
