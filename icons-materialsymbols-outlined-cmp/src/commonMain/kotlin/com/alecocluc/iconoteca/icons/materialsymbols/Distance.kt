package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Distance: ImageVector
    get() {
        if (_Distance != null) {
            return _Distance!!
        }
        _Distance = ImageVector.Builder(
            name = "Distance",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(307f, 849f)
                quadTo(240f, 818f, 240f, 770f)
                quadTo(240f, 744f, 263f, 720.5f)
                quadTo(286f, 697f, 326f, 682f)
                lineTo(371f, 724f)
                quadTo(351f, 729f, 332f, 742.5f)
                quadTo(313f, 756f, 299f, 770f)
                quadTo(316f, 790f, 369.5f, 805f)
                quadTo(423f, 820f, 480f, 820f)
                quadTo(537f, 820f, 591f, 805f)
                quadTo(645f, 790f, 662f, 770f)
                quadTo(648f, 755f, 627f, 742f)
                quadTo(606f, 729f, 586f, 724f)
                lineTo(632f, 682f)
                quadTo(674f, 697f, 697f, 720.5f)
                quadTo(720f, 744f, 720f, 770f)
                quadTo(720f, 818f, 653f, 849f)
                quadTo(586f, 880f, 480f, 880f)
                quadTo(374f, 880f, 307f, 849f)
                close()
                moveTo(481f, 685f)
                quadTo(590f, 604f, 645f, 521f)
                quadTo(700f, 438f, 700f, 366f)
                quadTo(700f, 254f, 629f, 197f)
                quadTo(558f, 140f, 480f, 140f)
                quadTo(403f, 140f, 331.5f, 197f)
                quadTo(260f, 254f, 260f, 366f)
                quadTo(260f, 439f, 315f, 518f)
                quadTo(370f, 597f, 481f, 685f)
                close()
                moveTo(480f, 760f)
                quadTo(340f, 656f, 270f, 558f)
                quadTo(200f, 460f, 200f, 366f)
                quadTo(200f, 295f, 225.5f, 241.5f)
                quadTo(251f, 188f, 291.5f, 152f)
                quadTo(332f, 116f, 381.5f, 98f)
                quadTo(431f, 80f, 480f, 80f)
                quadTo(529f, 80f, 579f, 98f)
                quadTo(629f, 116f, 669f, 152f)
                quadTo(709f, 188f, 734.5f, 241.5f)
                quadTo(760f, 295f, 760f, 366f)
                quadTo(760f, 460f, 690.5f, 558f)
                quadTo(621f, 656f, 480f, 760f)
                close()
                moveTo(480f, 440f)
                quadTo(513f, 440f, 536.5f, 416.5f)
                quadTo(560f, 393f, 560f, 360f)
                quadTo(560f, 327f, 536.5f, 303.5f)
                quadTo(513f, 280f, 480f, 280f)
                quadTo(447f, 280f, 423.5f, 303.5f)
                quadTo(400f, 327f, 400f, 360f)
                quadTo(400f, 393f, 423.5f, 416.5f)
                quadTo(447f, 440f, 480f, 440f)
                close()
                moveTo(480f, 360f)
                close()
            }
        }.build()
        return _Distance!!
    }

@Suppress("ObjectPropertyName")
private var _Distance: ImageVector? = null
