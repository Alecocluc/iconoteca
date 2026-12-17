package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Man3: ImageVector
    get() {
        if (_Man3 != null) {
            return _Man3!!
        }
        _Man3 = ImageVector.Builder(
            name = "Man3",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(420f, 860f)
                lineTo(420f, 610f)
                lineTo(370f, 610f)
                quadTo(357.25f, 610f, 348.63f, 601.37f)
                quadTo(340f, 592.75f, 340f, 580f)
                lineTo(340f, 357f)
                quadTo(340f, 332.25f, 357.63f, 314.62f)
                quadTo(375.25f, 297f, 400f, 297f)
                lineTo(560f, 297f)
                quadTo(584.75f, 297f, 602.38f, 314.62f)
                quadTo(620f, 332.25f, 620f, 357f)
                lineTo(620f, 580f)
                quadTo(620f, 592.75f, 611.38f, 601.37f)
                quadTo(602.75f, 610f, 590f, 610f)
                lineTo(540f, 610f)
                lineTo(540f, 860f)
                quadTo(540f, 872.75f, 531.35f, 881.37f)
                quadTo(522.71f, 890f, 509.93f, 890f)
                lineTo(449.78f, 890f)
                quadTo(437f, 890f, 428.5f, 881.37f)
                quadTo(420f, 872.75f, 420f, 860f)
                close()
                moveTo(459f, 225f)
                lineTo(418f, 184f)
                quadTo(409f, 175f, 409f, 163f)
                quadTo(409f, 151f, 418f, 142f)
                lineTo(459f, 101f)
                quadTo(468f, 92f, 480f, 92f)
                quadTo(492f, 92f, 501f, 101f)
                lineTo(542f, 142f)
                quadTo(551f, 151f, 551f, 163f)
                quadTo(551f, 175f, 542f, 184f)
                lineTo(501f, 225f)
                quadTo(492f, 234f, 480f, 234f)
                quadTo(468f, 234f, 459f, 225f)
                close()
            }
        }.build()
        return _Man3!!
    }

@Suppress("ObjectPropertyName")
private var _Man3: ImageVector? = null
