package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HeartSmile: ImageVector
    get() {
        if (_HeartSmile != null) {
            return _HeartSmile!!
        }
        _HeartSmile = ImageVector.Builder(
            name = "HeartSmile",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(583.5f, 575f)
                quadTo(629f, 540f, 644f, 483f)
                lineTo(581f, 484f)
                quadTo(567f, 514f, 540f, 532f)
                quadTo(513f, 550f, 480f, 550f)
                quadTo(447f, 550f, 420f, 532f)
                quadTo(393f, 514f, 379f, 484f)
                lineTo(316f, 484f)
                quadTo(331f, 540f, 376.5f, 575f)
                quadTo(422f, 610f, 480f, 610f)
                quadTo(538f, 610f, 583.5f, 575f)
                close()
                moveTo(398.5f, 398.5f)
                quadTo(410f, 387f, 410f, 370f)
                quadTo(410f, 353f, 398.5f, 341.5f)
                quadTo(387f, 330f, 370f, 330f)
                quadTo(353f, 330f, 341.5f, 341.5f)
                quadTo(330f, 353f, 330f, 370f)
                quadTo(330f, 387f, 341.5f, 398.5f)
                quadTo(353f, 410f, 370f, 410f)
                quadTo(387f, 410f, 398.5f, 398.5f)
                close()
                moveTo(618.5f, 398.5f)
                quadTo(630f, 387f, 630f, 370f)
                quadTo(630f, 353f, 618.5f, 341.5f)
                quadTo(607f, 330f, 590f, 330f)
                quadTo(573f, 330f, 561.5f, 341.5f)
                quadTo(550f, 353f, 550f, 370f)
                quadTo(550f, 387f, 561.5f, 398.5f)
                quadTo(573f, 410f, 590f, 410f)
                quadTo(607f, 410f, 618.5f, 398.5f)
                close()
                moveTo(480f, 839f)
                lineTo(439f, 803f)
                quadTo(333f, 709f, 263.5f, 639.5f)
                quadTo(194f, 570f, 153f, 515.5f)
                quadTo(112f, 461f, 96f, 416.5f)
                quadTo(80f, 372f, 80f, 327f)
                quadTo(80f, 239f, 140.5f, 179.5f)
                quadTo(201f, 120f, 290f, 120f)
                quadTo(347f, 120f, 395.5f, 147f)
                quadTo(444f, 174f, 480f, 225f)
                quadTo(522f, 171f, 569f, 145.5f)
                quadTo(616f, 120f, 670f, 120f)
                quadTo(759f, 120f, 819.5f, 179.5f)
                quadTo(880f, 239f, 880f, 327f)
                quadTo(880f, 372f, 864f, 416.5f)
                quadTo(848f, 461f, 807f, 515.5f)
                quadTo(766f, 570f, 697f, 639.5f)
                quadTo(628f, 709f, 521f, 803f)
                lineTo(480f, 839f)
                close()
            }
        }.build()
        return _HeartSmile!!
    }

@Suppress("ObjectPropertyName")
private var _HeartSmile: ImageVector? = null
