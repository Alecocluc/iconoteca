package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.StepOver: ImageVector
    get() {
        if (_StepOver != null) {
            return _StepOver!!
        }
        _StepOver = ImageVector.Builder(
            name = "StepOver",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(402f, 727.88f)
                quadTo(370f, 695.76f, 370f, 649.88f)
                quadTo(370f, 604f, 402.12f, 572f)
                quadTo(434.24f, 540f, 480.12f, 540f)
                quadTo(526f, 540f, 558f, 572.12f)
                quadTo(590f, 604.24f, 590f, 650.12f)
                quadTo(590f, 696f, 557.88f, 728f)
                quadTo(525.76f, 760f, 479.88f, 760f)
                quadTo(434f, 760f, 402f, 727.88f)
                close()
                moveTo(716f, 410f)
                quadTo(684f, 343f, 620.83f, 301.5f)
                quadTo(557.66f, 260f, 480f, 260f)
                quadTo(395f, 260f, 329f, 308.5f)
                quadTo(263f, 357f, 236f, 435f)
                quadTo(231f, 448.84f, 220.58f, 459.42f)
                quadTo(210.17f, 470f, 196f, 470f)
                quadTo(183f, 470f, 176.5f, 457.5f)
                quadTo(170f, 445f, 174f, 431f)
                quadTo(203f, 329f, 287f, 264.5f)
                quadTo(371f, 200f, 479f, 200f)
                quadTo(560f, 200f, 628f, 237f)
                quadTo(696f, 274f, 740f, 336f)
                lineTo(740f, 230f)
                quadTo(740f, 217.25f, 748.68f, 208.62f)
                quadTo(757.35f, 200f, 770.18f, 200f)
                quadTo(783f, 200f, 791.5f, 208.62f)
                quadTo(800f, 217.25f, 800f, 230f)
                lineTo(800f, 440f)
                quadTo(800f, 452.75f, 791.38f, 461.37f)
                quadTo(782.75f, 470f, 770f, 470f)
                lineTo(560f, 470f)
                quadTo(547.25f, 470f, 538.63f, 461.32f)
                quadTo(530f, 452.65f, 530f, 439.82f)
                quadTo(530f, 427f, 538.63f, 418.5f)
                quadTo(547.25f, 410f, 560f, 410f)
                lineTo(716f, 410f)
                close()
            }
        }.build()
        return _StepOver!!
    }

@Suppress("ObjectPropertyName")
private var _StepOver: ImageVector? = null
