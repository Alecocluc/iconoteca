package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Helicopter: ImageVector
    get() {
        if (_Helicopter != null) {
            return _Helicopter!!
        }
        _Helicopter = ImageVector.Builder(
            name = "Helicopter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(370f, 530f)
                lineTo(370f, 260f)
                lineTo(360f, 260f)
                quadTo(251f, 260f, 175.5f, 335.83f)
                quadTo(100f, 411.67f, 100f, 520f)
                lineTo(100f, 530f)
                lineTo(370f, 530f)
                close()
                moveTo(540f, 700f)
                lineTo(540f, 260f)
                lineTo(430f, 260f)
                lineTo(430f, 590f)
                lineTo(100f, 590f)
                lineTo(100f, 700f)
                lineTo(540f, 700f)
                close()
                moveTo(600f, 574f)
                lineTo(860f, 546f)
                lineTo(860f, 460f)
                lineTo(600f, 460f)
                lineTo(600f, 574f)
                close()
                moveTo(520f, 880f)
                lineTo(120f, 880f)
                lineTo(120f, 820f)
                lineTo(520f, 820f)
                lineTo(520f, 880f)
                close()
                moveTo(600f, 760f)
                lineTo(100f, 760f)
                quadTo(75.25f, 760f, 57.63f, 742.37f)
                quadTo(40f, 724.75f, 40f, 700f)
                lineTo(40f, 520f)
                quadTo(40f, 386f, 133f, 293f)
                quadTo(226f, 200f, 360f, 200f)
                lineTo(600f, 200f)
                lineTo(600f, 400f)
                lineTo(800f, 400f)
                lineTo(840f, 320f)
                lineTo(920f, 320f)
                lineTo(920f, 600f)
                lineTo(600f, 634f)
                lineTo(600f, 760f)
                close()
                moveTo(760f, 140f)
                lineTo(120f, 140f)
                lineTo(120f, 80f)
                lineTo(760f, 80f)
                lineTo(760f, 140f)
                close()
                moveTo(600f, 574f)
                lineTo(600f, 460f)
                lineTo(600f, 574f)
                close()
                moveTo(540f, 700f)
                close()
            }
        }.build()
        return _Helicopter!!
    }

@Suppress("ObjectPropertyName")
private var _Helicopter: ImageVector? = null
