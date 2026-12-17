package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.XCircle: ImageVector
    get() {
        if (_XCircle != null) {
            return _XCircle!!
        }
        _XCircle = ImageVector.Builder(
            name = "XCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(479f, 501f)
                lineTo(588f, 680f)
                quadTo(594f, 690f, 603.5f, 691.5f)
                quadTo(613f, 693f, 621f, 688f)
                quadTo(629f, 683f, 632f, 674.5f)
                quadTo(635f, 666f, 628f, 655f)
                lineTo(509f, 470f)
                lineTo(619f, 302f)
                quadTo(625f, 293f, 622f, 285f)
                quadTo(619f, 277f, 612f, 272f)
                quadTo(605f, 267f, 596.5f, 268f)
                quadTo(588f, 269f, 582f, 279f)
                lineTo(481f, 441f)
                lineTo(380f, 279f)
                quadTo(374f, 269f, 365.5f, 268f)
                quadTo(357f, 267f, 349f, 272f)
                quadTo(341f, 277f, 338f, 286f)
                quadTo(335f, 295f, 342f, 305f)
                lineTo(451f, 471f)
                lineTo(330f, 658f)
                quadTo(324f, 667f, 327f, 675f)
                quadTo(330f, 683f, 337f, 688f)
                quadTo(344f, 693f, 353f, 692f)
                quadTo(362f, 691f, 368f, 681f)
                lineTo(479f, 501f)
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
                moveTo(480f, 820f)
                quadTo(621f, 820f, 720.5f, 721f)
                quadTo(820f, 622f, 820f, 480f)
                quadTo(820f, 339f, 720.5f, 239.5f)
                quadTo(621f, 140f, 480f, 140f)
                quadTo(338f, 140f, 239f, 239.5f)
                quadTo(140f, 339f, 140f, 480f)
                quadTo(140f, 622f, 239f, 721f)
                quadTo(338f, 820f, 480f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _XCircle!!
    }

@Suppress("ObjectPropertyName")
private var _XCircle: ImageVector? = null
