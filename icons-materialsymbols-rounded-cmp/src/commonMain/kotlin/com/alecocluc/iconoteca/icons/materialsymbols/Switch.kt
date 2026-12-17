package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Switch: ImageVector
    get() {
        if (_Switch != null) {
            return _Switch!!
        }
        _Switch = ImageVector.Builder(
            name = "Switch",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(740f, 80f)
                quadTo(764f, 80f, 782f, 98f)
                quadTo(800f, 116f, 800f, 140f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
                moveTo(355f, 675f)
                lineTo(604f, 675f)
                quadTo(616.75f, 675f, 625.38f, 666.37f)
                quadTo(634f, 657.75f, 634f, 645f)
                lineTo(634f, 316f)
                quadTo(634f, 303.25f, 625.38f, 294.62f)
                quadTo(616.75f, 286f, 604f, 286f)
                lineTo(355f, 286f)
                quadTo(342.25f, 286f, 333.63f, 294.62f)
                quadTo(325f, 303.25f, 325f, 316f)
                lineTo(325f, 645f)
                quadTo(325f, 657.75f, 333.63f, 666.37f)
                quadTo(342.25f, 675f, 355f, 675f)
                close()
                moveTo(385f, 615f)
                lineTo(385f, 428f)
                lineTo(574f, 428f)
                lineTo(574f, 615f)
                lineTo(385f, 615f)
                close()
                moveTo(480.47f, 232f)
                quadTo(488.93f, 232f, 494.47f, 226.47f)
                quadTo(500f, 220.93f, 500f, 212.47f)
                quadTo(500f, 204f, 494.47f, 198f)
                quadTo(488.93f, 192f, 480.47f, 192f)
                quadTo(472f, 192f, 466f, 198f)
                quadTo(460f, 204f, 460f, 212.47f)
                quadTo(460f, 220.93f, 466f, 226.47f)
                quadTo(472f, 232f, 480.47f, 232f)
                close()
                moveTo(480.47f, 767f)
                quadTo(488.93f, 767f, 494.47f, 761.47f)
                quadTo(500f, 755.93f, 500f, 747.47f)
                quadTo(500f, 739f, 494.47f, 733f)
                quadTo(488.93f, 727f, 480.47f, 727f)
                quadTo(472f, 727f, 466f, 733f)
                quadTo(460f, 739f, 460f, 747.47f)
                quadTo(460f, 755.93f, 466f, 761.47f)
                quadTo(472f, 767f, 480.47f, 767f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Switch!!
    }

@Suppress("ObjectPropertyName")
private var _Switch: ImageVector? = null
