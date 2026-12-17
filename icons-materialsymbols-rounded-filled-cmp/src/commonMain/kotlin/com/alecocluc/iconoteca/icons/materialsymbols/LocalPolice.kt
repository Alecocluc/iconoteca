package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LocalPolice: ImageVector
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
                moveTo(480f, 520f)
                lineTo(563f, 583f)
                quadTo(568f, 586f, 572.5f, 583f)
                quadTo(577f, 580f, 575f, 575f)
                lineTo(540f, 472f)
                lineTo(627f, 410f)
                quadTo(632f, 407f, 630f, 401.5f)
                quadTo(628f, 396f, 623f, 396f)
                lineTo(518f, 396f)
                lineTo(487f, 295f)
                quadTo(485f, 290f, 480f, 290f)
                quadTo(475f, 290f, 473f, 295f)
                lineTo(442f, 396f)
                lineTo(337f, 396f)
                quadTo(332f, 396f, 330f, 401.5f)
                quadTo(328f, 407f, 333f, 410f)
                lineTo(418f, 472f)
                lineTo(382f, 575f)
                quadTo(380f, 580f, 384.5f, 583.5f)
                quadTo(389f, 587f, 394f, 584f)
                lineTo(480f, 520f)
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
            }
        }.build()
        return _LocalPolice!!
    }

@Suppress("ObjectPropertyName")
private var _LocalPolice: ImageVector? = null
