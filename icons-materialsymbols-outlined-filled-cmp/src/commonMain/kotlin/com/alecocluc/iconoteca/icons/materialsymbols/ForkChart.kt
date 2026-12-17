package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ForkChart: ImageVector
    get() {
        if (_ForkChart != null) {
            return _ForkChart!!
        }
        _ForkChart = ImageVector.Builder(
            name = "ForkChart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 800f)
                lineTo(120f, 490f)
                quadTo(94f, 483f, 77f, 462f)
                quadTo(60f, 441f, 60f, 412f)
                lineTo(60f, 220f)
                quadTo(60f, 212f, 66f, 206f)
                quadTo(72f, 200f, 80f, 200f)
                quadTo(88f, 200f, 94f, 206f)
                quadTo(100f, 212f, 100f, 220f)
                lineTo(100f, 360f)
                lineTo(130f, 360f)
                lineTo(130f, 220f)
                quadTo(130f, 212f, 136f, 206f)
                quadTo(142f, 200f, 150f, 200f)
                quadTo(158f, 200f, 164f, 206f)
                quadTo(170f, 212f, 170f, 220f)
                lineTo(170f, 360f)
                lineTo(200f, 360f)
                lineTo(200f, 220f)
                quadTo(200f, 212f, 206f, 206f)
                quadTo(212f, 200f, 220f, 200f)
                quadTo(228f, 200f, 234f, 206f)
                quadTo(240f, 212f, 240f, 220f)
                lineTo(240f, 412f)
                quadTo(240f, 441f, 223f, 462f)
                quadTo(206f, 483f, 180f, 490f)
                lineTo(180f, 800f)
                lineTo(120f, 800f)
                close()
                moveTo(846f, 276f)
                quadTo(881f, 318f, 900.5f, 369.85f)
                quadTo(920f, 421.69f, 920f, 480.35f)
                quadTo(920f, 539f, 900.5f, 591f)
                quadTo(881f, 643f, 846f, 685f)
                lineTo(642f, 480f)
                lineTo(846f, 276f)
                close()
                moveTo(630f, 161f)
                quadTo(680f, 166f, 724f, 185f)
                quadTo(768f, 204f, 804f, 234f)
                lineTo(630f, 408f)
                lineTo(630f, 161f)
                close()
                moveTo(600f, 801f)
                quadTo(465.58f, 801f, 372.29f, 707.71f)
                quadTo(279f, 614.42f, 279f, 480f)
                quadTo(279f, 354.97f, 363f, 263.49f)
                quadTo(447f, 172f, 570f, 161f)
                lineTo(570f, 493.07f)
                lineTo(804f, 727f)
                quadTo(762f, 762f, 709.93f, 781.5f)
                quadTo(657.86f, 801f, 600f, 801f)
                close()
            }
        }.build()
        return _ForkChart!!
    }

@Suppress("ObjectPropertyName")
private var _ForkChart: ImageVector? = null
