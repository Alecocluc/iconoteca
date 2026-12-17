package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Forest: ImageVector
    get() {
        if (_Forest != null) {
            return _Forest!!
        }
        _Forest = ImageVector.Builder(
            name = "Forest",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(543f, 850f)
                lineTo(543f, 761f)
                lineTo(658f, 761f)
                lineTo(658f, 850f)
                quadTo(658f, 863f, 649.5f, 871.5f)
                quadTo(641f, 880f, 628f, 880f)
                lineTo(573f, 880f)
                quadTo(560f, 880f, 551.5f, 871.5f)
                quadTo(543f, 863f, 543f, 850f)
                close()
                moveTo(303f, 850f)
                lineTo(303f, 731f)
                lineTo(57f, 731f)
                quadTo(39f, 731f, 30f, 715f)
                quadTo(21f, 699f, 32f, 684f)
                lineTo(189f, 457f)
                lineTo(152f, 457f)
                quadTo(134f, 457f, 125f, 441f)
                quadTo(116f, 425f, 127f, 410f)
                lineTo(335f, 115f)
                quadTo(340f, 109f, 346.5f, 105.5f)
                quadTo(353f, 102f, 360f, 102f)
                quadTo(367f, 102f, 373.5f, 105.5f)
                quadTo(380f, 109f, 385f, 115f)
                lineTo(593f, 410f)
                quadTo(604f, 425f, 595f, 441f)
                quadTo(586f, 457f, 568f, 457f)
                lineTo(532f, 457f)
                lineTo(689f, 684f)
                quadTo(700f, 699f, 691f, 715f)
                quadTo(682f, 731f, 664f, 731f)
                lineTo(418f, 731f)
                lineTo(418f, 850f)
                quadTo(418f, 863f, 409.5f, 871.5f)
                quadTo(401f, 880f, 388f, 880f)
                lineTo(333f, 880f)
                quadTo(320f, 880f, 311.5f, 871.5f)
                quadTo(303f, 863f, 303f, 850f)
                close()
                moveTo(758f, 731f)
                lineTo(590f, 487f)
                lineTo(626f, 487f)
                quadTo(644f, 487f, 652.5f, 471f)
                quadTo(661f, 455f, 650f, 440f)
                lineTo(499f, 223f)
                lineTo(575f, 115f)
                quadTo(580f, 109f, 586.5f, 105.5f)
                quadTo(593f, 102f, 600f, 102f)
                quadTo(607f, 102f, 613.5f, 105.5f)
                quadTo(620f, 109f, 625f, 115f)
                lineTo(833f, 410f)
                quadTo(844f, 425f, 835f, 441f)
                quadTo(826f, 457f, 808f, 457f)
                lineTo(772f, 457f)
                lineTo(928f, 684f)
                quadTo(939f, 699f, 930f, 715f)
                quadTo(921f, 731f, 903f, 731f)
                lineTo(758f, 731f)
                close()
            }
        }.build()
        return _Forest!!
    }

@Suppress("ObjectPropertyName")
private var _Forest: ImageVector? = null
