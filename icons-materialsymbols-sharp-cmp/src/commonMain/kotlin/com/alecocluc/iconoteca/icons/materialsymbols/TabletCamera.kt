package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.TabletCamera: ImageVector
    get() {
        if (_TabletCamera != null) {
            return _TabletCamera!!
        }
        _TabletCamera = ImageVector.Builder(
            name = "TabletCamera",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 800f)
                lineTo(40f, 160f)
                lineTo(920f, 160f)
                lineTo(920f, 800f)
                lineTo(770f, 800f)
                lineTo(770f, 220f)
                lineTo(190f, 220f)
                lineTo(190f, 800f)
                lineTo(40f, 800f)
                close()
                moveTo(100f, 740f)
                lineTo(130f, 740f)
                lineTo(130f, 220f)
                lineTo(100f, 220f)
                lineTo(100f, 740f)
                close()
                moveTo(830f, 740f)
                lineTo(860f, 740f)
                lineTo(860f, 220f)
                lineTo(830f, 220f)
                lineTo(830f, 740f)
                close()
                moveTo(300f, 880f)
                lineTo(300f, 600f)
                lineTo(400f, 600f)
                lineTo(440f, 560f)
                lineTo(520f, 560f)
                lineTo(560f, 600f)
                lineTo(660f, 600f)
                lineTo(660f, 880f)
                lineTo(300f, 880f)
                close()
                moveTo(529.5f, 789.5f)
                quadTo(550f, 769f, 550f, 740f)
                quadTo(550f, 711f, 529.5f, 690.5f)
                quadTo(509f, 670f, 480f, 670f)
                quadTo(451f, 670f, 430.5f, 690.5f)
                quadTo(410f, 711f, 410f, 740f)
                quadTo(410f, 769f, 430.5f, 789.5f)
                quadTo(451f, 810f, 480f, 810f)
                quadTo(509f, 810f, 529.5f, 789.5f)
                close()
                moveTo(100f, 220f)
                lineTo(130f, 220f)
                lineTo(100f, 220f)
                close()
                moveTo(830f, 220f)
                lineTo(860f, 220f)
                lineTo(830f, 220f)
                close()
            }
        }.build()
        return _TabletCamera!!
    }

@Suppress("ObjectPropertyName")
private var _TabletCamera: ImageVector? = null
