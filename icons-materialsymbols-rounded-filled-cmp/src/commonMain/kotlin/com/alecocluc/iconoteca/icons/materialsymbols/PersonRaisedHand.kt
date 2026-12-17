package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PersonRaisedHand: ImageVector
    get() {
        if (_PersonRaisedHand != null) {
            return _PersonRaisedHand!!
        }
        _PersonRaisedHand = ImageVector.Builder(
            name = "PersonRaisedHand",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(110f, 920f)
                quadTo(97f, 920f, 88.5f, 911.5f)
                quadTo(80f, 903f, 80f, 890f)
                quadTo(80f, 877f, 88.5f, 868.5f)
                quadTo(97f, 860f, 110f, 860f)
                lineTo(850f, 860f)
                quadTo(863f, 860f, 871.5f, 868.5f)
                quadTo(880f, 877f, 880f, 890f)
                quadTo(880f, 903f, 871.5f, 911.5f)
                quadTo(863f, 920f, 850f, 920f)
                lineTo(110f, 920f)
                close()
                moveTo(190f, 800f)
                quadTo(177f, 800f, 168.5f, 791.5f)
                quadTo(160f, 783f, 160f, 770f)
                lineTo(160f, 590f)
                quadTo(121f, 499f, 106f, 442.5f)
                quadTo(91f, 386f, 91f, 329f)
                quadTo(91f, 271f, 105.5f, 207f)
                quadTo(120f, 143f, 146f, 86f)
                quadTo(156f, 64f, 172.5f, 52.5f)
                quadTo(189f, 41f, 209f, 41f)
                quadTo(236f, 41f, 250f, 58.5f)
                quadTo(264f, 76f, 264f, 111f)
                lineTo(264f, 242f)
                quadTo(264f, 286f, 281f, 325f)
                quadTo(298f, 364f, 327.5f, 393f)
                quadTo(357f, 422f, 396f, 438.5f)
                quadTo(435f, 455f, 480f, 455f)
                quadTo(561f, 455f, 621f, 467f)
                quadTo(681f, 479f, 721f, 502f)
                quadTo(761f, 525f, 780.5f, 560.5f)
                quadTo(800f, 596f, 800f, 644f)
                lineTo(800f, 770f)
                quadTo(800f, 783f, 791.5f, 791.5f)
                quadTo(783f, 800f, 770f, 800f)
                lineTo(390f, 800f)
                lineTo(390f, 763f)
                quadTo(390f, 725f, 416f, 697.5f)
                quadTo(442f, 670f, 480f, 670f)
                lineTo(600f, 670f)
                quadTo(613f, 670f, 621.5f, 661.5f)
                quadTo(630f, 653f, 630f, 640f)
                quadTo(630f, 627f, 621.5f, 618.5f)
                quadTo(613f, 610f, 600f, 610f)
                lineTo(480f, 610f)
                quadTo(417f, 610f, 373.5f, 655f)
                quadTo(330f, 700f, 330f, 763f)
                lineTo(330f, 800f)
                lineTo(190f, 800f)
                close()
                moveTo(367f, 353f)
                quadTo(320f, 306f, 320f, 240f)
                quadTo(320f, 174f, 367f, 127f)
                quadTo(414f, 80f, 480f, 80f)
                quadTo(546f, 80f, 593f, 127f)
                quadTo(640f, 174f, 640f, 240f)
                quadTo(640f, 306f, 593f, 353f)
                quadTo(546f, 400f, 480f, 400f)
                quadTo(414f, 400f, 367f, 353f)
                close()
            }
        }.build()
        return _PersonRaisedHand!!
    }

@Suppress("ObjectPropertyName")
private var _PersonRaisedHand: ImageVector? = null
