package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MobiledataArrows: ImageVector
    get() {
        if (_MobiledataArrows != null) {
            return _MobiledataArrows!!
        }
        _MobiledataArrows = ImageVector.Builder(
            name = "MobiledataArrows",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(318f, 724f)
                lineTo(318f, 412f)
                quadTo(318f, 399f, 326.5f, 390.5f)
                quadTo(335f, 382f, 348f, 382f)
                quadTo(361f, 382f, 369.5f, 390.5f)
                quadTo(378f, 399f, 378f, 412f)
                lineTo(378f, 724f)
                lineTo(436f, 666f)
                quadTo(445f, 657f, 457.5f, 657f)
                quadTo(470f, 657f, 479f, 666f)
                quadTo(488f, 675f, 488f, 687.5f)
                quadTo(488f, 700f, 479f, 709f)
                lineTo(369f, 819f)
                quadTo(360f, 828f, 348f, 828f)
                quadTo(336f, 828f, 327f, 819f)
                lineTo(217f, 709f)
                quadTo(208f, 700f, 208.5f, 687.5f)
                quadTo(209f, 675f, 218f, 666f)
                quadTo(227f, 657f, 239.5f, 657f)
                quadTo(252f, 657f, 261f, 666f)
                lineTo(318f, 724f)
                close()
                moveTo(571f, 236f)
                lineTo(513f, 294f)
                quadTo(504f, 303f, 492f, 302.5f)
                quadTo(480f, 302f, 471f, 293f)
                quadTo(462f, 284f, 462f, 271.5f)
                quadTo(462f, 259f, 471f, 250f)
                lineTo(580f, 141f)
                quadTo(589f, 132f, 601f, 132f)
                quadTo(613f, 132f, 622f, 141f)
                lineTo(732f, 251f)
                quadTo(741f, 260f, 741f, 272f)
                quadTo(741f, 284f, 732f, 293f)
                quadTo(723f, 302f, 710.5f, 302f)
                quadTo(698f, 302f, 689f, 293f)
                lineTo(631f, 236f)
                lineTo(631f, 559f)
                quadTo(631f, 572f, 622.5f, 580.5f)
                quadTo(614f, 589f, 601f, 589f)
                quadTo(588f, 589f, 579.5f, 580.5f)
                quadTo(571f, 572f, 571f, 559f)
                lineTo(571f, 236f)
                close()
            }
        }.build()
        return _MobiledataArrows!!
    }

@Suppress("ObjectPropertyName")
private var _MobiledataArrows: ImageVector? = null
