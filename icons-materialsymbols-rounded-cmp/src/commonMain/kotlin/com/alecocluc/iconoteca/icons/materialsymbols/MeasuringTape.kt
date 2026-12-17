package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MeasuringTape: ImageVector
    get() {
        if (_MeasuringTape != null) {
            return _MeasuringTape!!
        }
        _MeasuringTape = ImageVector.Builder(
            name = "MeasuringTape",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(540f, 800f)
                lineTo(260f, 800f)
                quadTo(235.25f, 800f, 217.63f, 782.37f)
                quadTo(200f, 764.75f, 200f, 740f)
                lineTo(200f, 460f)
                quadTo(200f, 318f, 299f, 219f)
                quadTo(398f, 120f, 540f, 120f)
                quadTo(682f, 120f, 781f, 219f)
                quadTo(880f, 318f, 880f, 460f)
                quadTo(880f, 602f, 781f, 701f)
                quadTo(682f, 800f, 540f, 800f)
                close()
                moveTo(540f, 740f)
                quadTo(656.31f, 740f, 738.15f, 658.22f)
                quadTo(820f, 576.43f, 820f, 460.22f)
                quadTo(820f, 344f, 738.22f, 262f)
                quadTo(656.43f, 180f, 540.22f, 180f)
                quadTo(424f, 180f, 342f, 261.85f)
                quadTo(260f, 343.69f, 260f, 460f)
                lineTo(260f, 740f)
                lineTo(540f, 740f)
                close()
                moveTo(639f, 559f)
                quadTo(680f, 518f, 680f, 460f)
                quadTo(680f, 402f, 639f, 361f)
                quadTo(598f, 320f, 540f, 320f)
                quadTo(482f, 320f, 441f, 361f)
                quadTo(400f, 402f, 400f, 460f)
                quadTo(400f, 518f, 441f, 559f)
                quadTo(482f, 600f, 540f, 600f)
                quadTo(598f, 600f, 639f, 559f)
                close()
                moveTo(483.5f, 516.74f)
                quadTo(460f, 493.47f, 460f, 460.24f)
                quadTo(460f, 427f, 483.26f, 403.5f)
                quadTo(506.53f, 380f, 539.76f, 380f)
                quadTo(573f, 380f, 596.5f, 403.26f)
                quadTo(620f, 426.53f, 620f, 459.76f)
                quadTo(620f, 493f, 596.74f, 516.5f)
                quadTo(573.47f, 540f, 540.24f, 540f)
                quadTo(507f, 540f, 483.5f, 516.74f)
                close()
                moveTo(109.82f, 800f)
                quadTo(97f, 800f, 88.5f, 791.37f)
                quadTo(80f, 782.75f, 80f, 770f)
                lineTo(80f, 630f)
                quadTo(80f, 617.25f, 88.68f, 608.62f)
                quadTo(97.35f, 600f, 110.18f, 600f)
                quadTo(123f, 600f, 131.5f, 608.62f)
                quadTo(140f, 617.25f, 140f, 630f)
                lineTo(140f, 770f)
                quadTo(140f, 782.75f, 131.32f, 791.37f)
                quadTo(122.65f, 800f, 109.82f, 800f)
                close()
                moveTo(540f, 460f)
                close()
            }
        }.build()
        return _MeasuringTape!!
    }

@Suppress("ObjectPropertyName")
private var _MeasuringTape: ImageVector? = null
