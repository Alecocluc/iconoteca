package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LocalPolice: ImageVector
    get() {
        if (_LocalPolice != null) {
            return _LocalPolice!!
        }
        _LocalPolice = ImageVector.Builder(
            name = "LocalPolice",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 529f)
                lineTo(563f, 592f)
                quadTo(568f, 595f, 572.5f, 592f)
                quadTo(577f, 589f, 575f, 584f)
                lineTo(540f, 481f)
                lineTo(627f, 419f)
                quadTo(632f, 416f, 630f, 410.5f)
                quadTo(628f, 405f, 623f, 405f)
                lineTo(518f, 405f)
                lineTo(487f, 304f)
                quadTo(485f, 299f, 480f, 299f)
                quadTo(475f, 299f, 473f, 304f)
                lineTo(442f, 405f)
                lineTo(337f, 405f)
                quadTo(332f, 405f, 330f, 410.5f)
                quadTo(328f, 416f, 333f, 419f)
                lineTo(418f, 481f)
                lineTo(382f, 584f)
                quadTo(380f, 589f, 384.5f, 592.5f)
                quadTo(389f, 596f, 394f, 593f)
                lineTo(480f, 529f)
                close()
                moveTo(470.5f, 875f)
                quadTo(466f, 874f, 461f, 872f)
                quadTo(322f, 825f, 241f, 703.5f)
                quadTo(160f, 582f, 160f, 437f)
                lineTo(160f, 241f)
                quadTo(160f, 222f, 171f, 206.5f)
                quadTo(182f, 191f, 199f, 184f)
                lineTo(459f, 87f)
                quadTo(470f, 83f, 480f, 83f)
                quadTo(490f, 83f, 501f, 87f)
                lineTo(761f, 184f)
                quadTo(778f, 191f, 789f, 206.5f)
                quadTo(800f, 222f, 800f, 241f)
                lineTo(800f, 437f)
                quadTo(800f, 582f, 719f, 703.5f)
                quadTo(638f, 825f, 499f, 872f)
                quadTo(494f, 874f, 489.5f, 875f)
                quadTo(485f, 876f, 480f, 876f)
                quadTo(475f, 876f, 470.5f, 875f)
                close()
                moveTo(480f, 817f)
                quadTo(595f, 779f, 667.5f, 673.5f)
                quadTo(740f, 568f, 740f, 437f)
                lineTo(740f, 241f)
                lineTo(480f, 143f)
                lineTo(220f, 241f)
                lineTo(220f, 437f)
                quadTo(220f, 568f, 292.5f, 673.5f)
                quadTo(365f, 779f, 480f, 817f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _LocalPolice!!
    }

@Suppress("ObjectPropertyName")
private var _LocalPolice: ImageVector? = null
