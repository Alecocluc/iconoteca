package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Flaky: ImageVector
    get() {
        if (_Flaky != null) {
            return _Flaky!!
        }
        _Flaky = ImageVector.Builder(
            name = "Flaky",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(395f, 880f, 322f, 849.5f)
                quadTo(249f, 819f, 195f, 765f)
                quadTo(141f, 711f, 110.5f, 638f)
                quadTo(80f, 565f, 80f, 480f)
                quadTo(80f, 396f, 110.5f, 323f)
                quadTo(141f, 250f, 195f, 196f)
                quadTo(249f, 142f, 322f, 111f)
                quadTo(395f, 80f, 480f, 80f)
                quadTo(564f, 80f, 637f, 111f)
                quadTo(710f, 142f, 764f, 196f)
                quadTo(818f, 250f, 849f, 323f)
                quadTo(880f, 396f, 880f, 480f)
                quadTo(880f, 565f, 849f, 638f)
                quadTo(818f, 711f, 764f, 765f)
                quadTo(710f, 819f, 637f, 849.5f)
                quadTo(564f, 880f, 480f, 880f)
                close()
                moveTo(294f, 442f)
                lineTo(350f, 385f)
                lineTo(406f, 442f)
                lineTo(442f, 406f)
                lineTo(385f, 350f)
                lineTo(442f, 294f)
                lineTo(406f, 258f)
                lineTo(350f, 315f)
                lineTo(294f, 258f)
                lineTo(258f, 294f)
                lineTo(315f, 350f)
                lineTo(258f, 406f)
                lineTo(294f, 442f)
                close()
                moveTo(480f, 820f)
                quadTo(625f, 820f, 722.5f, 722.5f)
                quadTo(820f, 625f, 820f, 480f)
                quadTo(820f, 408f, 794f, 346f)
                quadTo(768f, 284f, 722f, 238f)
                lineTo(238f, 722f)
                quadTo(284f, 768f, 346f, 794f)
                quadTo(408f, 820f, 480f, 820f)
                close()
                moveTo(562f, 697f)
                lineTo(473f, 608f)
                lineTo(508f, 572f)
                lineTo(562f, 626f)
                lineTo(662f, 527f)
                lineTo(697f, 562f)
                lineTo(562f, 697f)
                close()
            }
        }.build()
        return _Flaky!!
    }

@Suppress("ObjectPropertyName")
private var _Flaky: ImageVector? = null
