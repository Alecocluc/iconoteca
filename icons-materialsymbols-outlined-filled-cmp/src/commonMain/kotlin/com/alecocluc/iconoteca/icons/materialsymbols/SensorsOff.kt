package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SensorsOff: ImageVector
    get() {
        if (_SensorsOff != null) {
            return _SensorsOff!!
        }
        _SensorsOff = ImageVector.Builder(
            name = "SensorsOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(813f, 899f)
                lineTo(317f, 403f)
                quadTo(309f, 420f, 304.5f, 440f)
                quadTo(300f, 460f, 300f, 480f)
                quadTo(300f, 518f, 314f, 550f)
                quadTo(328f, 582f, 353f, 607f)
                lineTo(310f, 650f)
                quadTo(278f, 618f, 259f, 574.5f)
                quadTo(240f, 531f, 240f, 480f)
                quadTo(240f, 446f, 248.5f, 415.5f)
                quadTo(257f, 385f, 273f, 359f)
                lineTo(201f, 287f)
                quadTo(172f, 329f, 156f, 377.5f)
                quadTo(140f, 426f, 140f, 480f)
                quadTo(140f, 551f, 166.5f, 612f)
                quadTo(193f, 673f, 240f, 720f)
                lineTo(197f, 763f)
                quadTo(143f, 709f, 111.5f, 636.5f)
                quadTo(80f, 564f, 80f, 480f)
                quadTo(80f, 413f, 100.5f, 353f)
                quadTo(121f, 293f, 157f, 243f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
                moveTo(802f, 716f)
                lineTo(759f, 673f)
                quadTo(788f, 631f, 804f, 582.5f)
                quadTo(820f, 534f, 820f, 480f)
                quadTo(820f, 409f, 793.5f, 348f)
                quadTo(767f, 287f, 720f, 240f)
                lineTo(763f, 197f)
                quadTo(817f, 252f, 848.5f, 324.5f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 546f, 859.5f, 605.5f)
                quadTo(839f, 665f, 802f, 716f)
                close()
                moveTo(687f, 601f)
                lineTo(643f, 557f)
                quadTo(651f, 540f, 655.5f, 520f)
                quadTo(660f, 500f, 660f, 480f)
                quadTo(660f, 442f, 646f, 410f)
                quadTo(632f, 378f, 607f, 353f)
                lineTo(650f, 310f)
                quadTo(682f, 342f, 701f, 385.5f)
                quadTo(720f, 429f, 720f, 480f)
                quadTo(720f, 513f, 711.5f, 543.5f)
                quadTo(703f, 574f, 687f, 601f)
                close()
            }
        }.build()
        return _SensorsOff!!
    }

@Suppress("ObjectPropertyName")
private var _SensorsOff: ImageVector? = null
