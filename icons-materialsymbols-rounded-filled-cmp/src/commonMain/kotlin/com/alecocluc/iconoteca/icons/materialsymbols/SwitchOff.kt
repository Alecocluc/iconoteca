package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SwitchOff: ImageVector
    get() {
        if (_SwitchOff != null) {
            return _SwitchOff!!
        }
        _SwitchOff = ImageVector.Builder(
            name = "SwitchOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(740f, 80f)
                quadTo(764f, 80f, 782f, 98f)
                quadTo(800f, 116f, 800f, 140f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(740f, 80f)
                close()
                moveTo(605f, 285f)
                lineTo(356f, 285f)
                quadTo(343.25f, 285f, 334.63f, 293.62f)
                quadTo(326f, 302.25f, 326f, 315f)
                lineTo(326f, 644f)
                quadTo(326f, 656.75f, 334.63f, 665.37f)
                quadTo(343.25f, 674f, 356f, 674f)
                lineTo(605f, 674f)
                quadTo(617.75f, 674f, 626.38f, 665.37f)
                quadTo(635f, 656.75f, 635f, 644f)
                lineTo(635f, 315f)
                quadTo(635f, 302.25f, 626.38f, 293.62f)
                quadTo(617.75f, 285f, 605f, 285f)
                close()
                moveTo(575f, 345f)
                lineTo(575f, 532f)
                lineTo(386f, 532f)
                lineTo(386f, 345f)
                lineTo(575f, 345f)
                close()
                moveTo(480.53f, 757f)
                quadTo(472.07f, 757f, 466.53f, 762.53f)
                quadTo(461f, 768.07f, 461f, 776.53f)
                quadTo(461f, 785f, 466.53f, 791f)
                quadTo(472.07f, 797f, 480.53f, 797f)
                quadTo(489f, 797f, 495f, 791f)
                quadTo(501f, 785f, 501f, 776.53f)
                quadTo(501f, 768.07f, 495f, 762.53f)
                quadTo(489f, 757f, 480.53f, 757f)
                close()
                moveTo(480.53f, 162f)
                quadTo(472.07f, 162f, 466.53f, 167.53f)
                quadTo(461f, 173.07f, 461f, 181.53f)
                quadTo(461f, 190f, 466.53f, 196f)
                quadTo(472.07f, 202f, 480.53f, 202f)
                quadTo(489f, 202f, 495f, 196f)
                quadTo(501f, 190f, 501f, 181.53f)
                quadTo(501f, 173.07f, 495f, 167.53f)
                quadTo(489f, 162f, 480.53f, 162f)
                close()
            }
        }.build()
        return _SwitchOff!!
    }

@Suppress("ObjectPropertyName")
private var _SwitchOff: ImageVector? = null
