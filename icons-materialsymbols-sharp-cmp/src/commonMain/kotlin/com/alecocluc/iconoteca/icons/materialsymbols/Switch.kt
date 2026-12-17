package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Switch: ImageVector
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
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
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
                moveTo(479f, 233f)
                quadTo(488f, 233f, 493.5f, 227.33f)
                quadTo(499f, 221.67f, 499f, 213f)
                quadTo(499f, 205f, 493.5f, 199f)
                quadTo(488f, 193f, 479f, 193f)
                quadTo(471f, 193f, 465f, 199.07f)
                quadTo(459f, 205.14f, 459f, 213.23f)
                quadTo(459f, 222f, 465f, 227.5f)
                quadTo(471f, 233f, 479f, 233f)
                close()
                moveTo(479f, 768f)
                quadTo(488f, 768f, 493.5f, 762.33f)
                quadTo(499f, 756.67f, 499f, 748f)
                quadTo(499f, 740f, 493.5f, 734f)
                quadTo(488f, 728f, 479f, 728f)
                quadTo(471f, 728f, 465f, 734.07f)
                quadTo(459f, 740.14f, 459f, 748.23f)
                quadTo(459f, 757f, 465f, 762.5f)
                quadTo(471f, 768f, 479f, 768f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Switch!!
    }

@Suppress("ObjectPropertyName")
private var _Switch: ImageVector? = null
