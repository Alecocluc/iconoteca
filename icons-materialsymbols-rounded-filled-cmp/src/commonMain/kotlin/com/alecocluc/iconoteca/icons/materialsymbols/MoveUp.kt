package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MoveUp: ImageVector
    get() {
        if (_MoveUp != null) {
            return _MoveUp!!
        }
        _MoveUp = ImageVector.Builder(
            name = "MoveUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 800f)
                quadTo(203f, 800f, 121.5f, 718.5f)
                quadTo(40f, 637f, 40f, 520f)
                quadTo(40f, 402f, 123.5f, 322.5f)
                quadTo(207f, 243f, 323f, 249f)
                lineTo(259f, 184f)
                quadTo(250f, 175f, 250f, 162.5f)
                quadTo(250f, 150f, 259f, 141f)
                quadTo(268f, 132f, 280f, 132f)
                quadTo(292f, 132f, 301f, 141f)
                lineTo(419f, 259f)
                quadTo(428f, 268f, 428f, 280f)
                quadTo(428f, 292f, 419f, 301f)
                lineTo(302f, 418f)
                quadTo(293f, 427f, 280.5f, 427f)
                quadTo(268f, 427f, 259f, 418f)
                quadTo(250f, 409f, 249.5f, 397f)
                quadTo(249f, 385f, 258f, 376f)
                lineTo(326f, 308f)
                quadTo(234f, 306f, 167f, 367.5f)
                quadTo(100f, 429f, 100f, 520f)
                quadTo(100f, 612f, 164f, 676f)
                quadTo(228f, 740f, 320f, 740f)
                lineTo(410f, 740f)
                quadTo(423f, 740f, 431.5f, 748.5f)
                quadTo(440f, 757f, 440f, 770f)
                quadTo(440f, 783f, 431.5f, 791.5f)
                quadTo(423f, 800f, 410f, 800f)
                lineTo(320f, 800f)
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
                moveTo(580f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 580f)
                lineTo(580f, 580f)
                lineTo(580f, 740f)
                close()
            }
        }.build()
        return _MoveUp!!
    }

@Suppress("ObjectPropertyName")
private var _MoveUp: ImageVector? = null
