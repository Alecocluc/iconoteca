package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.OfflinePinOff: ImageVector
    get() {
        if (_OfflinePinOff != null) {
            return _OfflinePinOff!!
        }
        _OfflinePinOff = ImageVector.Builder(
            name = "OfflinePinOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 680f)
                lineTo(320f, 620f)
                lineTo(620f, 620f)
                lineTo(680f, 680f)
                lineTo(320f, 680f)
                close()
                moveTo(813f, 899f)
                lineTo(718f, 804f)
                quadTo(666f, 842f, 605.09f, 861f)
                quadTo(544.18f, 880f, 480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 415.82f, 99f, 354.91f)
                quadTo(118f, 294f, 156f, 242f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
                moveTo(804f, 718f)
                lineTo(761f, 675f)
                quadTo(790f, 631f, 805f, 581.47f)
                quadTo(820f, 531.94f, 820f, 480f)
                quadTo(820f, 337.62f, 721.19f, 238.81f)
                quadTo(622.38f, 140f, 480f, 140f)
                quadTo(428.06f, 140f, 378.53f, 155f)
                quadTo(329f, 170f, 285f, 199f)
                lineTo(242f, 156f)
                quadTo(294f, 118f, 354.91f, 99f)
                quadTo(415.82f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 544.18f, 861f, 605.09f)
                quadTo(842f, 666f, 804f, 718f)
                close()
                moveTo(675f, 761f)
                lineTo(199f, 285f)
                quadTo(170f, 329f, 155f, 378.53f)
                quadTo(140f, 428.06f, 140f, 480f)
                quadTo(140f, 622.37f, 238.81f, 721.19f)
                quadTo(337.63f, 820f, 480f, 820f)
                quadTo(531.94f, 820f, 581.47f, 805f)
                quadTo(631f, 790f, 675f, 761f)
                close()
                moveTo(553f, 407f)
                close()
                moveTo(408f, 552f)
                close()
                moveTo(494f, 407f)
                lineTo(616f, 285f)
                lineTo(661f, 330f)
                lineTo(539f, 452f)
                lineTo(494f, 407f)
                close()
            }
        }.build()
        return _OfflinePinOff!!
    }

@Suppress("ObjectPropertyName")
private var _OfflinePinOff: ImageVector? = null
