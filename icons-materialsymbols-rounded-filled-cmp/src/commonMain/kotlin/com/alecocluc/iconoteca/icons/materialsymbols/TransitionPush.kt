package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TransitionPush: ImageVector
    get() {
        if (_TransitionPush != null) {
            return _TransitionPush!!
        }
        _TransitionPush = ImageVector.Builder(
            name = "TransitionPush",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(420f, 800f)
                lineTo(367f, 800f)
                quadTo(355f, 800f, 346.5f, 791f)
                quadTo(338f, 782f, 338f, 770f)
                quadTo(338f, 758f, 347f, 749.5f)
                quadTo(356f, 741f, 368f, 741f)
                lineTo(420f, 741f)
                lineTo(420f, 220f)
                lineTo(368f, 220f)
                quadTo(355f, 220f, 346.5f, 211.5f)
                quadTo(338f, 203f, 338f, 190f)
                quadTo(338f, 177f, 346.5f, 168.5f)
                quadTo(355f, 160f, 368f, 160f)
                lineTo(420f, 160f)
                quadTo(444f, 160f, 462f, 178f)
                quadTo(480f, 196f, 480f, 220f)
                lineTo(480f, 740f)
                quadTo(480f, 764f, 462f, 782f)
                quadTo(444f, 800f, 420f, 800f)
                close()
                moveTo(620f, 800f)
                quadTo(596f, 800f, 578f, 782f)
                quadTo(560f, 764f, 560f, 740f)
                lineTo(560f, 220f)
                quadTo(560f, 196f, 578f, 178f)
                quadTo(596f, 160f, 620f, 160f)
                lineTo(860f, 160f)
                quadTo(884f, 160f, 902f, 178f)
                quadTo(920f, 196f, 920f, 220f)
                lineTo(920f, 740f)
                quadTo(920f, 764f, 902f, 782f)
                quadTo(884f, 800f, 860f, 800f)
                lineTo(620f, 800f)
                close()
                moveTo(245f, 510f)
                lineTo(70f, 510f)
                quadTo(57f, 510f, 48.5f, 501.5f)
                quadTo(40f, 493f, 40f, 480f)
                quadTo(40f, 467f, 48.5f, 458.5f)
                quadTo(57f, 450f, 70f, 450f)
                lineTo(245f, 450f)
                lineTo(190f, 395f)
                quadTo(181f, 386f, 181f, 374f)
                quadTo(181f, 362f, 190f, 353f)
                quadTo(199f, 344f, 211f, 344f)
                quadTo(223f, 344f, 232f, 353f)
                lineTo(339f, 459f)
                quadTo(344f, 464f, 346f, 469f)
                quadTo(348f, 474f, 348f, 480f)
                quadTo(348f, 486f, 346f, 491f)
                quadTo(344f, 496f, 339f, 501f)
                lineTo(233f, 609f)
                quadTo(224f, 618f, 211.5f, 618f)
                quadTo(199f, 618f, 190f, 609f)
                quadTo(181f, 600f, 181f, 588f)
                quadTo(181f, 576f, 190f, 567f)
                lineTo(245f, 510f)
                close()
            }
        }.build()
        return _TransitionPush!!
    }

@Suppress("ObjectPropertyName")
private var _TransitionPush: ImageVector? = null
