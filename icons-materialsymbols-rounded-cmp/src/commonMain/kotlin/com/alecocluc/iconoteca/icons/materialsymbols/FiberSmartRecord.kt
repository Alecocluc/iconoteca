package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FiberSmartRecord: ImageVector
    get() {
        if (_FiberSmartRecord != null) {
            return _FiberSmartRecord!!
        }
        _FiberSmartRecord = ImageVector.Builder(
            name = "FiberSmartRecord",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 760f)
                quadTo(243f, 760f, 161.5f, 678.5f)
                quadTo(80f, 597f, 80f, 480f)
                quadTo(80f, 363f, 161.5f, 281.5f)
                quadTo(243f, 200f, 360f, 200f)
                quadTo(477f, 200f, 558.5f, 281.5f)
                quadTo(640f, 363f, 640f, 480f)
                quadTo(640f, 597f, 558.5f, 678.5f)
                quadTo(477f, 760f, 360f, 760f)
                close()
                moveTo(360f, 480f)
                close()
                moveTo(683f, 744f)
                quadTo(668f, 749f, 656.5f, 739.5f)
                quadTo(645f, 730f, 645f, 713f)
                quadTo(645f, 705f, 651f, 697.5f)
                quadTo(657f, 690f, 665f, 688f)
                quadTo(734f, 668f, 777f, 609.5f)
                quadTo(820f, 551f, 820f, 477f)
                quadTo(820f, 403f, 777f, 345f)
                quadTo(734f, 287f, 665f, 267f)
                quadTo(657f, 265f, 651f, 257.5f)
                quadTo(645f, 250f, 645f, 241f)
                quadTo(645f, 224f, 656.5f, 215f)
                quadTo(668f, 206f, 683f, 211f)
                quadTo(770f, 237f, 825f, 310f)
                quadTo(880f, 383f, 880f, 477f)
                quadTo(880f, 571f, 825f, 644f)
                quadTo(770f, 717f, 683f, 744f)
                close()
                moveTo(360f, 700f)
                quadTo(452f, 700f, 516f, 636f)
                quadTo(580f, 572f, 580f, 480f)
                quadTo(580f, 388f, 516f, 324f)
                quadTo(452f, 260f, 360f, 260f)
                quadTo(268f, 260f, 204f, 324f)
                quadTo(140f, 388f, 140f, 480f)
                quadTo(140f, 572f, 204f, 636f)
                quadTo(268f, 700f, 360f, 700f)
                close()
            }
        }.build()
        return _FiberSmartRecord!!
    }

@Suppress("ObjectPropertyName")
private var _FiberSmartRecord: ImageVector? = null
