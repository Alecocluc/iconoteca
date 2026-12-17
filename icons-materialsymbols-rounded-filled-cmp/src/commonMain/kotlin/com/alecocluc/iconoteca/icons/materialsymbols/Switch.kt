package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Switch: ImageVector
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
                moveTo(480.47f, 203f)
                quadTo(488.93f, 203f, 494.47f, 197.47f)
                quadTo(500f, 191.93f, 500f, 183.47f)
                quadTo(500f, 175f, 494.47f, 169f)
                quadTo(488.93f, 163f, 480.47f, 163f)
                quadTo(472f, 163f, 466f, 169f)
                quadTo(460f, 175f, 460f, 183.47f)
                quadTo(460f, 191.93f, 466f, 197.47f)
                quadTo(472f, 203f, 480.47f, 203f)
                close()
                moveTo(480.47f, 798f)
                quadTo(488.93f, 798f, 494.47f, 792.47f)
                quadTo(500f, 786.93f, 500f, 778.47f)
                quadTo(500f, 770f, 494.47f, 764f)
                quadTo(488.93f, 758f, 480.47f, 758f)
                quadTo(472f, 758f, 466f, 764f)
                quadTo(460f, 770f, 460f, 778.47f)
                quadTo(460f, 786.93f, 466f, 792.47f)
                quadTo(472f, 798f, 480.47f, 798f)
                close()
            }
        }.build()
        return _Switch!!
    }

@Suppress("ObjectPropertyName")
private var _Switch: ImageVector? = null
