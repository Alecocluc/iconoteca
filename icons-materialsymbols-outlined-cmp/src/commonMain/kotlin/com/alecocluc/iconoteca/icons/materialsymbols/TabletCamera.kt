package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TabletCamera: ImageVector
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
                moveTo(770f, 800f)
                lineTo(770f, 220f)
                lineTo(190f, 220f)
                lineTo(190f, 800f)
                lineTo(99.8f, 800f)
                quadTo(75f, 800f, 57.5f, 782.37f)
                quadTo(40f, 764.75f, 40f, 740f)
                lineTo(40f, 220f)
                quadTo(40f, 195.25f, 57.63f, 177.62f)
                quadTo(75.25f, 160f, 100f, 160f)
                lineTo(860f, 160f)
                quadTo(884.75f, 160f, 902.38f, 177.62f)
                quadTo(920f, 195.25f, 920f, 220f)
                lineTo(920f, 740f)
                quadTo(920f, 764.75f, 902.38f, 782.37f)
                quadTo(884.75f, 800f, 860f, 800f)
                lineTo(770f, 800f)
                close()
                moveTo(130f, 220f)
                lineTo(100f, 220f)
                lineTo(100f, 740f)
                lineTo(130f, 740f)
                lineTo(130f, 220f)
                close()
                moveTo(830f, 220f)
                lineTo(830f, 740f)
                lineTo(860f, 740f)
                lineTo(860f, 220f)
                lineTo(830f, 220f)
                close()
                moveTo(830f, 220f)
                lineTo(860f, 220f)
                lineTo(830f, 220f)
                close()
                moveTo(130f, 220f)
                lineTo(100f, 220f)
                lineTo(130f, 220f)
                close()
                moveTo(360f, 880f)
                quadTo(335f, 880f, 317.5f, 862.5f)
                quadTo(300f, 845f, 300f, 820f)
                lineTo(300f, 660f)
                quadTo(300f, 635f, 317.5f, 617.5f)
                quadTo(335f, 600f, 360f, 600f)
                lineTo(400f, 600f)
                lineTo(440f, 560f)
                lineTo(520f, 560f)
                lineTo(560f, 600f)
                lineTo(600f, 600f)
                quadTo(625f, 600f, 642.5f, 617.5f)
                quadTo(660f, 635f, 660f, 660f)
                lineTo(660f, 820f)
                quadTo(660f, 845f, 642.5f, 862.5f)
                quadTo(625f, 880f, 600f, 880f)
                lineTo(360f, 880f)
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
            }
        }.build()
        return _TabletCamera!!
    }

@Suppress("ObjectPropertyName")
private var _TabletCamera: ImageVector? = null
