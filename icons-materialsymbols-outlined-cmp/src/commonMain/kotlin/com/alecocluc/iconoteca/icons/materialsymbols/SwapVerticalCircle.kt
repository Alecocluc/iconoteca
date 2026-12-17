package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SwapVerticalCircle: ImageVector
    get() {
        if (_SwapVerticalCircle != null) {
            return _SwapVerticalCircle!!
        }
        _SwapVerticalCircle = ImageVector.Builder(
            name = "SwapVerticalCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(564f, 746f)
                lineTo(720f, 590f)
                lineTo(677f, 548f)
                lineTo(594f, 631f)
                lineTo(594f, 440f)
                lineTo(534f, 440f)
                lineTo(534f, 631f)
                lineTo(453f, 549f)
                lineTo(410f, 592f)
                lineTo(564f, 746f)
                close()
                moveTo(368f, 520f)
                lineTo(428f, 520f)
                lineTo(428f, 329f)
                lineTo(510f, 410f)
                lineTo(552f, 368f)
                lineTo(398f, 214f)
                lineTo(242f, 370f)
                lineTo(285f, 412f)
                lineTo(368f, 329f)
                lineTo(368f, 520f)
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
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _SwapVerticalCircle!!
    }

@Suppress("ObjectPropertyName")
private var _SwapVerticalCircle: ImageVector? = null
