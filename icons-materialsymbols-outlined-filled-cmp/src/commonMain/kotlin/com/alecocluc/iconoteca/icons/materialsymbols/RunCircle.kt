package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.RunCircle: ImageVector
    get() {
        if (_RunCircle != null) {
            return _RunCircle!!
        }
        _RunCircle = ImageVector.Builder(
            name = "RunCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(525f, 715f)
                lineTo(525f, 575f)
                lineTo(472f, 517f)
                lineTo(450f, 628f)
                lineTo(310f, 599f)
                lineTo(316f, 570f)
                lineTo(427f, 593f)
                lineTo(469f, 383f)
                lineTo(395f, 411f)
                lineTo(395f, 475f)
                lineTo(365f, 475f)
                lineTo(365f, 389f)
                lineTo(493f, 343f)
                quadTo(507f, 338f, 519f, 342.5f)
                quadTo(531f, 347f, 537f, 361f)
                quadTo(560f, 409f, 589.5f, 426f)
                quadTo(619f, 443f, 635f, 445f)
                lineTo(635f, 475f)
                quadTo(614f, 473f, 582f, 454.5f)
                quadTo(550f, 436f, 521f, 398f)
                lineTo(502f, 506f)
                lineTo(555f, 563f)
                lineTo(555f, 715f)
                lineTo(525f, 715f)
                close()
                moveTo(530f, 320f)
                quadTo(518f, 320f, 509f, 311f)
                quadTo(500f, 302f, 500f, 290f)
                quadTo(500f, 277f, 509f, 268.5f)
                quadTo(518f, 260f, 530f, 260f)
                quadTo(543f, 260f, 551.5f, 268.5f)
                quadTo(560f, 277f, 560f, 290f)
                quadTo(560f, 302f, 551.5f, 311f)
                quadTo(543f, 320f, 530f, 320f)
                close()
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(480f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                quadTo(820f, 621f, 820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480f, 820f)
                close()
            }
        }.build()
        return _RunCircle!!
    }

@Suppress("ObjectPropertyName")
private var _RunCircle: ImageVector? = null
