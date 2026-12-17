package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Switch: ImageVector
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
                moveTo(160f, 880f)
                lineTo(160f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(325f, 675f)
                lineTo(634f, 675f)
                lineTo(634f, 286f)
                lineTo(325f, 286f)
                lineTo(325f, 675f)
                close()
                moveTo(385f, 615f)
                lineTo(385f, 428f)
                lineTo(574f, 428f)
                lineTo(574f, 615f)
                lineTo(385f, 615f)
                close()
                moveTo(479f, 203f)
                quadTo(488f, 203f, 493.5f, 197.33f)
                quadTo(499f, 191.67f, 499f, 183f)
                quadTo(499f, 175f, 493.5f, 169f)
                quadTo(488f, 163f, 479f, 163f)
                quadTo(471f, 163f, 465f, 169.07f)
                quadTo(459f, 175.14f, 459f, 183.23f)
                quadTo(459f, 192f, 465f, 197.5f)
                quadTo(471f, 203f, 479f, 203f)
                close()
                moveTo(479f, 798f)
                quadTo(488f, 798f, 493.5f, 792.33f)
                quadTo(499f, 786.67f, 499f, 778f)
                quadTo(499f, 770f, 493.5f, 764f)
                quadTo(488f, 758f, 479f, 758f)
                quadTo(471f, 758f, 465f, 764.07f)
                quadTo(459f, 770.14f, 459f, 778.23f)
                quadTo(459f, 787f, 465f, 792.5f)
                quadTo(471f, 798f, 479f, 798f)
                close()
            }
        }.build()
        return _Switch!!
    }

@Suppress("ObjectPropertyName")
private var _Switch: ImageVector? = null
