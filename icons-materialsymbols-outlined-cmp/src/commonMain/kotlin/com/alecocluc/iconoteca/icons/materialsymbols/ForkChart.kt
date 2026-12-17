package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ForkChart: ImageVector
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
                moveTo(600f, 801f)
                quadTo(466f, 801f, 372.5f, 707.5f)
                quadTo(279f, 614f, 279f, 480f)
                quadTo(279f, 347f, 372.5f, 253.5f)
                quadTo(466f, 160f, 600f, 160f)
                quadTo(733f, 160f, 826.5f, 253.5f)
                quadTo(920f, 347f, 920f, 480f)
                quadTo(920f, 614f, 826.5f, 707.5f)
                quadTo(733f, 801f, 600f, 801f)
                close()
                moveTo(803f, 319f)
                lineTo(642f, 480f)
                lineTo(803f, 642f)
                quadTo(829f, 608f, 844.5f, 567f)
                quadTo(860f, 526f, 860f, 480f)
                quadTo(860f, 434f, 844.5f, 393f)
                quadTo(829f, 352f, 803f, 319f)
                close()
                moveTo(630f, 222f)
                lineTo(630f, 408f)
                lineTo(761f, 277f)
                quadTo(733f, 255f, 700f, 241f)
                quadTo(667f, 227f, 630f, 222f)
                close()
                moveTo(600f, 741f)
                quadTo(646f, 741f, 687f, 725.5f)
                quadTo(728f, 710f, 761f, 684f)
                lineTo(570f, 493f)
                lineTo(570f, 222f)
                quadTo(472f, 233f, 405.5f, 306.5f)
                quadTo(339f, 380f, 339f, 480f)
                quadTo(339f, 589f, 415f, 665f)
                quadTo(491f, 741f, 600f, 741f)
                close()
            }
        }.build()
        return _ForkChart!!
    }

@Suppress("ObjectPropertyName")
private var _ForkChart: ImageVector? = null
