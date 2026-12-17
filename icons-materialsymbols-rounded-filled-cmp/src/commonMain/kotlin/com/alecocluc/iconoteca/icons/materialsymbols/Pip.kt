package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Pip: ImageVector
    get() {
        if (_Pip != null) {
            return _Pip!!
        }
        _Pip = ImageVector.Builder(
            name = "Pip",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(110f, 440f)
                quadTo(97.25f, 440f, 88.63f, 431.32f)
                quadTo(80f, 422.65f, 80f, 409.82f)
                quadTo(80f, 397f, 88.63f, 388.5f)
                quadTo(97.25f, 380f, 110f, 380f)
                lineTo(258f, 380f)
                lineTo(79f, 201f)
                quadTo(70f, 191.93f, 70f, 179.47f)
                quadTo(70f, 167f, 79.05f, 158f)
                quadTo(88.11f, 149f, 100.55f, 149f)
                quadTo(113f, 149f, 122f, 158f)
                lineTo(300f, 337f)
                lineTo(300f, 190f)
                quadTo(300f, 177.25f, 308.68f, 168.62f)
                quadTo(317.35f, 160f, 330.18f, 160f)
                quadTo(343f, 160f, 351.5f, 168.62f)
                quadTo(360f, 177.25f, 360f, 190f)
                lineTo(360f, 410f)
                quadTo(360f, 422.75f, 351.38f, 431.37f)
                quadTo(342.75f, 440f, 330f, 440f)
                lineTo(110f, 440f)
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
        return _Pip!!
    }

@Suppress("ObjectPropertyName")
private var _Pip: ImageVector? = null
