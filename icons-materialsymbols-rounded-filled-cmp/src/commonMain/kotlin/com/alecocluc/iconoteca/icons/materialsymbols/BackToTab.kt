package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BackToTab: ImageVector
    get() {
        if (_BackToTab != null) {
            return _BackToTab!!
        }
        _BackToTab = ImageVector.Builder(
            name = "BackToTab",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 263f)
                lineTo(140f, 410f)
                quadTo(140f, 422.75f, 131.32f, 431.37f)
                quadTo(122.65f, 440f, 109.82f, 440f)
                quadTo(97f, 440f, 88.5f, 431.37f)
                quadTo(80f, 422.75f, 80f, 410f)
                lineTo(80f, 190f)
                quadTo(80f, 177.25f, 88.63f, 168.62f)
                quadTo(97.25f, 160f, 110f, 160f)
                lineTo(330f, 160f)
                quadTo(342.75f, 160f, 351.38f, 168.68f)
                quadTo(360f, 177.35f, 360f, 190.18f)
                quadTo(360f, 203f, 351.38f, 211.5f)
                quadTo(342.75f, 220f, 330f, 220f)
                lineTo(182f, 220f)
                lineTo(361f, 399f)
                quadTo(370.23f, 408f, 370.62f, 420f)
                quadTo(371f, 432f, 361.95f, 441f)
                quadTo(352.89f, 450f, 340.45f, 450f)
                quadTo(328f, 450f, 319f, 441f)
                lineTo(140f, 263f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 540f)
                quadTo(80f, 527.25f, 88.68f, 518.62f)
                quadTo(97.35f, 510f, 110.18f, 510f)
                quadTo(123f, 510f, 131.5f, 518.62f)
                quadTo(140f, 527.25f, 140f, 540f)
                lineTo(140f, 740f)
                lineTo(450f, 740f)
                quadTo(462.75f, 740f, 471.38f, 748.68f)
                quadTo(480f, 757.35f, 480f, 770.18f)
                quadTo(480f, 783f, 471.38f, 791.5f)
                quadTo(462.75f, 800f, 450f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(828.5f, 511.37f)
                quadTo(820f, 502.75f, 820f, 490f)
                lineTo(820f, 220f)
                lineTo(460f, 220f)
                quadTo(447.25f, 220f, 438.63f, 211.32f)
                quadTo(430f, 202.65f, 430f, 189.82f)
                quadTo(430f, 177f, 438.63f, 168.5f)
                quadTo(447.25f, 160f, 460f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 490f)
                quadTo(880f, 502.75f, 871.32f, 511.37f)
                quadTo(862.65f, 520f, 849.82f, 520f)
                quadTo(837f, 520f, 828.5f, 511.37f)
                close()
                moveTo(570f, 800f)
                quadTo(557.25f, 800f, 548.63f, 791.37f)
                quadTo(540f, 782.75f, 540f, 770f)
                lineTo(540f, 610f)
                quadTo(540f, 597.25f, 548.63f, 588.62f)
                quadTo(557.25f, 580f, 570f, 580f)
                lineTo(850f, 580f)
                quadTo(862.75f, 580f, 871.38f, 588.62f)
                quadTo(880f, 597.25f, 880f, 610f)
                lineTo(880f, 770f)
                quadTo(880f, 782.75f, 871.38f, 791.37f)
                quadTo(862.75f, 800f, 850f, 800f)
                lineTo(570f, 800f)
                close()
            }
        }.build()
        return _BackToTab!!
    }

@Suppress("ObjectPropertyName")
private var _BackToTab: ImageVector? = null
