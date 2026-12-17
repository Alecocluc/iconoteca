package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.JoinRight: ImageVector
    get() {
        if (_JoinRight != null) {
            return _JoinRight!!
        }
        _JoinRight = ImageVector.Builder(
            name = "JoinRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(640f, 760f)
                quadTo(604f, 760f, 570.5f, 751.5f)
                quadTo(537f, 743f, 508f, 727f)
                quadTo(566f, 682f, 598f, 617.5f)
                quadTo(630f, 553f, 630f, 480f)
                quadTo(630f, 407f, 598f, 342.5f)
                quadTo(566f, 278f, 508f, 233f)
                quadTo(537f, 217f, 570.5f, 208.5f)
                quadTo(604f, 200f, 640f, 200f)
                quadTo(757f, 200f, 838.5f, 281.5f)
                quadTo(920f, 363f, 920f, 480f)
                quadTo(920f, 597f, 838.5f, 678.5f)
                quadTo(757f, 760f, 640f, 760f)
                close()
                moveTo(320f, 760f)
                quadTo(203f, 760f, 121.5f, 678.5f)
                quadTo(40f, 597f, 40f, 480f)
                quadTo(40f, 363f, 121.5f, 281.5f)
                quadTo(203f, 200f, 320f, 200f)
                quadTo(356f, 200f, 389.5f, 208.5f)
                quadTo(423f, 217f, 452f, 233f)
                quadTo(439f, 243f, 428f, 254f)
                quadTo(417f, 265f, 406f, 277f)
                quadTo(386f, 269f, 364.5f, 264.5f)
                quadTo(343f, 260f, 320f, 260f)
                quadTo(229f, 260f, 164.5f, 324f)
                quadTo(100f, 388f, 100f, 480f)
                quadTo(100f, 571f, 164.5f, 635.5f)
                quadTo(229f, 700f, 320f, 700f)
                quadTo(343f, 700f, 364.5f, 695.5f)
                quadTo(386f, 691f, 406f, 683f)
                quadTo(417f, 695f, 428f, 706f)
                quadTo(439f, 717f, 452f, 727f)
                quadTo(423f, 743f, 389.5f, 751.5f)
                quadTo(356f, 760f, 320f, 760f)
                close()
                moveTo(480f, 710f)
                quadTo(423f, 671f, 391.5f, 610f)
                quadTo(360f, 549f, 360f, 480f)
                quadTo(360f, 411f, 391.5f, 350f)
                quadTo(423f, 289f, 480f, 250f)
                quadTo(537f, 289f, 568.5f, 350f)
                quadTo(600f, 411f, 600f, 480f)
                quadTo(600f, 549f, 568.5f, 610f)
                quadTo(537f, 671f, 480f, 710f)
                close()
            }
        }.build()
        return _JoinRight!!
    }

@Suppress("ObjectPropertyName")
private var _JoinRight: ImageVector? = null
