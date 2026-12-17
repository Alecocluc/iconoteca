package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Guardian: ImageVector
    get() {
        if (_Guardian != null) {
            return _Guardian!!
        }
        _Guardian = ImageVector.Builder(
            name = "Guardian",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 920f)
                quadTo(294f, 920f, 167f, 852f)
                quadTo(40f, 784f, 40f, 685f)
                quadTo(40f, 606f, 113.5f, 550f)
                quadTo(187f, 494f, 310f, 479f)
                lineTo(310f, 539f)
                quadTo(214f, 548f, 157f, 588f)
                quadTo(100f, 628f, 100f, 685f)
                quadTo(100f, 754f, 214f, 807f)
                quadTo(328f, 860f, 480f, 860f)
                quadTo(632f, 860f, 746f, 807f)
                quadTo(860f, 754f, 860f, 685f)
                quadTo(860f, 627f, 802.5f, 587.5f)
                quadTo(745f, 548f, 650f, 539f)
                lineTo(650f, 479f)
                quadTo(772f, 493f, 846f, 549.5f)
                quadTo(920f, 606f, 920f, 685f)
                quadTo(920f, 785f, 793f, 852.5f)
                quadTo(666f, 920f, 480f, 920f)
                close()
                moveTo(370f, 756f)
                lineTo(370f, 302f)
                lineTo(160f, 302f)
                lineTo(160f, 242f)
                lineTo(800f, 242f)
                lineTo(800f, 302f)
                lineTo(590f, 302f)
                lineTo(590f, 756f)
                lineTo(530f, 756f)
                lineTo(530f, 551f)
                lineTo(430f, 551f)
                lineTo(430f, 756f)
                lineTo(370f, 756f)
                close()
                moveTo(480f, 182f)
                quadTo(451f, 182f, 430f, 161f)
                quadTo(409f, 140f, 409f, 111f)
                quadTo(409f, 82f, 430f, 61f)
                quadTo(451f, 40f, 480f, 40f)
                quadTo(509f, 40f, 530f, 61f)
                quadTo(551f, 82f, 551f, 111f)
                quadTo(551f, 140f, 530f, 161f)
                quadTo(509f, 182f, 480f, 182f)
                close()
            }
        }.build()
        return _Guardian!!
    }

@Suppress("ObjectPropertyName")
private var _Guardian: ImageVector? = null
