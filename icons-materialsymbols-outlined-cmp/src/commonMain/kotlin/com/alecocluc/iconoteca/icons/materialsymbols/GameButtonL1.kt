package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.GameButtonL1: ImageVector
    get() {
        if (_GameButtonL1 != null) {
            return _GameButtonL1!!
        }
        _GameButtonL1 = ImageVector.Builder(
            name = "GameButtonL1",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(585f, 621f)
                lineTo(633f, 621f)
                lineTo(633f, 339f)
                lineTo(593f, 339f)
                lineTo(502f, 411f)
                lineTo(527f, 444f)
                lineTo(585f, 397f)
                lineTo(585f, 621f)
                close()
                moveTo(328f, 621f)
                lineTo(501f, 621f)
                lineTo(501f, 575f)
                lineTo(378f, 575f)
                lineTo(378f, 340f)
                lineTo(328f, 340f)
                lineTo(328f, 621f)
                close()
                moveTo(880f, 160f)
                lineTo(880f, 646f)
                quadTo(880f, 709.52f, 835.5f, 754.76f)
                quadTo(791f, 800f, 727f, 800f)
                lineTo(233f, 800f)
                quadTo(169f, 800f, 124.5f, 754.76f)
                quadTo(80f, 709.52f, 80f, 646f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                close()
                moveTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 646f)
                quadTo(140f, 684.77f, 167.32f, 712.39f)
                quadTo(194.64f, 740f, 233f, 740f)
                lineTo(727f, 740f)
                quadTo(765.36f, 740f, 792.68f, 712.39f)
                quadTo(820f, 684.77f, 820f, 646f)
                lineTo(820f, 220f)
                close()
                moveTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(820f, 220f)
                close()
            }
        }.build()
        return _GameButtonL1!!
    }

@Suppress("ObjectPropertyName")
private var _GameButtonL1: ImageVector? = null
