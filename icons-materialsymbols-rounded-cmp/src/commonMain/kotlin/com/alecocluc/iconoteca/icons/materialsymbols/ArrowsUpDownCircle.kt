package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ArrowsUpDownCircle: ImageVector
    get() {
        if (_ArrowsUpDownCircle != null) {
            return _ArrowsUpDownCircle!!
        }
        _ArrowsUpDownCircle = ImageVector.Builder(
            name = "ArrowsUpDownCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(450f, 612f)
                lineTo(397f, 559f)
                quadTo(388f, 550f, 376f, 550f)
                quadTo(364f, 550f, 355f, 559f)
                quadTo(346f, 568f, 346f, 580f)
                quadTo(346f, 592f, 355f, 601f)
                lineTo(459f, 705f)
                quadTo(468f, 714f, 480f, 714f)
                quadTo(492f, 714f, 501f, 705f)
                lineTo(605f, 601f)
                quadTo(614f, 592f, 614f, 580f)
                quadTo(614f, 568f, 605f, 559f)
                quadTo(596f, 550f, 584f, 550f)
                quadTo(572f, 550f, 563f, 559f)
                lineTo(510f, 612f)
                lineTo(510f, 348f)
                lineTo(563f, 401f)
                quadTo(572f, 410f, 584f, 410f)
                quadTo(596f, 410f, 605f, 401f)
                quadTo(614f, 392f, 614f, 380f)
                quadTo(614f, 368f, 605f, 359f)
                lineTo(501f, 255f)
                quadTo(492f, 246f, 480f, 246f)
                quadTo(468f, 246f, 459f, 255f)
                lineTo(355f, 359f)
                quadTo(346f, 368f, 346f, 380f)
                quadTo(346f, 392f, 355f, 401f)
                quadTo(364f, 410f, 376f, 410f)
                quadTo(388f, 410f, 397f, 401f)
                lineTo(450f, 348f)
                lineTo(450f, 612f)
                close()
            }
        }.build()
        return _ArrowsUpDownCircle!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsUpDownCircle: ImageVector? = null
