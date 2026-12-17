package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MountainFlag: ImageVector
    get() {
        if (_MountainFlag != null) {
            return _MountainFlag!!
        }
        _MountainFlag = ImageVector.Builder(
            name = "MountainFlag",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 566f)
                close()
                moveTo(327f, 515f)
                lineTo(402f, 565f)
                lineTo(480f, 526f)
                lineTo(557f, 566f)
                lineTo(632f, 516f)
                lineTo(585f, 420f)
                lineTo(374f, 420f)
                lineTo(327f, 515f)
                close()
                moveTo(177f, 820f)
                lineTo(783f, 820f)
                lineTo(659f, 570f)
                lineTo(562f, 635f)
                lineTo(480f, 594f)
                lineTo(398f, 634f)
                lineTo(300f, 569f)
                lineTo(177f, 820f)
                close()
                moveTo(80f, 880f)
                lineTo(320f, 393f)
                quadTo(328f, 378f, 342.47f, 369f)
                quadTo(356.94f, 360f, 374f, 360f)
                lineTo(450f, 360f)
                lineTo(450f, 80f)
                lineTo(704f, 80f)
                lineTo(669f, 150f)
                lineTo(704f, 220f)
                lineTo(510f, 220f)
                lineTo(510f, 360f)
                lineTo(583f, 360f)
                quadTo(599.93f, 360f, 613.92f, 369f)
                quadTo(627.9f, 378f, 636f, 393f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
                close()
            }
        }.build()
        return _MountainFlag!!
    }

@Suppress("ObjectPropertyName")
private var _MountainFlag: ImageVector? = null
