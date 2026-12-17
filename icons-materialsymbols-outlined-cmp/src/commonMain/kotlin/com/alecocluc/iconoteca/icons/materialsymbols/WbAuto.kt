package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.WbAuto: ImageVector
    get() {
        if (_WbAuto != null) {
            return _WbAuto!!
        }
        _WbAuto = ImageVector.Builder(
            name = "WbAuto",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(183f, 610f)
                lineTo(227f, 610f)
                lineTo(256f, 529f)
                lineTo(385f, 529f)
                lineTo(414f, 610f)
                lineTo(458f, 610f)
                lineTo(341f, 305f)
                lineTo(300f, 305f)
                lineTo(183f, 610f)
                close()
                moveTo(268f, 494f)
                lineTo(319f, 352f)
                lineTo(322f, 352f)
                lineTo(373f, 494f)
                lineTo(268f, 494f)
                close()
                moveTo(323f, 760f)
                quadTo(206f, 760f, 124.5f, 678.5f)
                quadTo(43f, 597f, 43f, 480f)
                quadTo(43f, 363f, 124.5f, 281.5f)
                quadTo(206f, 200f, 323f, 200f)
                quadTo(409f, 200f, 479.5f, 247f)
                quadTo(550f, 294f, 581f, 374f)
                lineTo(565f, 305f)
                lineTo(608f, 305f)
                lineTo(662f, 537f)
                lineTo(664f, 537f)
                lineTo(728f, 305f)
                lineTo(758f, 305f)
                lineTo(822f, 537f)
                lineTo(876f, 305f)
                lineTo(917f, 305f)
                lineTo(845f, 610f)
                lineTo(802f, 610f)
                lineTo(743f, 396f)
                lineTo(739f, 396f)
                lineTo(680f, 610f)
                lineTo(637f, 610f)
                lineTo(604f, 471f)
                quadTo(606f, 590f, 523.5f, 675f)
                quadTo(441f, 760f, 323f, 760f)
                close()
                moveTo(323f, 700f)
                quadTo(415f, 700f, 479f, 636f)
                quadTo(543f, 572f, 543f, 480f)
                quadTo(543f, 388f, 479f, 324f)
                quadTo(415f, 260f, 323f, 260f)
                quadTo(231f, 260f, 167f, 324f)
                quadTo(103f, 388f, 103f, 480f)
                quadTo(103f, 572f, 167f, 636f)
                quadTo(231f, 700f, 323f, 700f)
                close()
                moveTo(323f, 480f)
                close()
            }
        }.build()
        return _WbAuto!!
    }

@Suppress("ObjectPropertyName")
private var _WbAuto: ImageVector? = null
