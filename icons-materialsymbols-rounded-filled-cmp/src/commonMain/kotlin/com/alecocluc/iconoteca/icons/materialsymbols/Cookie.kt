package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Cookie: ImageVector
    get() {
        if (_Cookie != null) {
            return _Cookie!!
        }
        _Cookie = ImageVector.Builder(
            name = "Cookie",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 398f, 111.5f, 325f)
                quadTo(143f, 252f, 197f, 197f)
                quadTo(251f, 142f, 323f, 110f)
                quadTo(395f, 78f, 476f, 78f)
                quadTo(508f, 78f, 527.5f, 93f)
                quadTo(547f, 108f, 552f, 140f)
                quadTo(560f, 198f, 602f, 238.5f)
                quadTo(644f, 279f, 701f, 287f)
                quadTo(722f, 290f, 734f, 303f)
                quadTo(746f, 316f, 751f, 340f)
                quadTo(756f, 371f, 777f, 395.5f)
                quadTo(798f, 420f, 827f, 434f)
                quadTo(858f, 449f, 870f, 470f)
                quadTo(882f, 491f, 878f, 523f)
                quadTo(871f, 597f, 837f, 662f)
                quadTo(803f, 727f, 749.5f, 775.5f)
                quadTo(696f, 824f, 627f, 852f)
                quadTo(558f, 880f, 480f, 880f)
                close()
                moveTo(420f, 402f)
                quadTo(446f, 402f, 464f, 384f)
                quadTo(482f, 366f, 482f, 340f)
                quadTo(482f, 314f, 464f, 296f)
                quadTo(446f, 278f, 420f, 278f)
                quadTo(394f, 278f, 376f, 296f)
                quadTo(358f, 314f, 358f, 340f)
                quadTo(358f, 366f, 376f, 384f)
                quadTo(394f, 402f, 420f, 402f)
                close()
                moveTo(340f, 602f)
                quadTo(366f, 602f, 384f, 584f)
                quadTo(402f, 566f, 402f, 540f)
                quadTo(402f, 514f, 384f, 496f)
                quadTo(366f, 478f, 340f, 478f)
                quadTo(314f, 478f, 296f, 496f)
                quadTo(278f, 514f, 278f, 540f)
                quadTo(278f, 566f, 296f, 584f)
                quadTo(314f, 602f, 340f, 602f)
                close()
                moveTo(600f, 640f)
                quadTo(617f, 640f, 628.5f, 628.5f)
                quadTo(640f, 617f, 640f, 600f)
                quadTo(640f, 583f, 628.5f, 571.5f)
                quadTo(617f, 560f, 600f, 560f)
                quadTo(583f, 560f, 571.5f, 571.5f)
                quadTo(560f, 583f, 560f, 600f)
                quadTo(560f, 617f, 571.5f, 628.5f)
                quadTo(583f, 640f, 600f, 640f)
                close()
            }
        }.build()
        return _Cookie!!
    }

@Suppress("ObjectPropertyName")
private var _Cookie: ImageVector? = null
