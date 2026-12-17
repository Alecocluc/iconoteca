package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Helicopter: ImageVector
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
                quadTo(251f, 260f, 175.5f, 336f)
                quadTo(100f, 412f, 100f, 520f)
                lineTo(100f, 530f)
                lineTo(370f, 530f)
                close()
                moveTo(520f, 880f)
                lineTo(120f, 880f)
                lineTo(120f, 820f)
                lineTo(520f, 820f)
                lineTo(520f, 880f)
                close()
                moveTo(600f, 760f)
                lineTo(100f, 760f)
                quadTo(75f, 760f, 57.5f, 742.5f)
                quadTo(40f, 725f, 40f, 700f)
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
            }
        }.build()
        return _Helicopter!!
    }

@Suppress("ObjectPropertyName")
private var _Helicopter: ImageVector? = null
