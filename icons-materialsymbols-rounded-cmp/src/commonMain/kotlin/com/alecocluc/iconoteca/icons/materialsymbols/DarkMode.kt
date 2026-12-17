package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.DarkMode: ImageVector
    get() {
        if (_DarkMode != null) {
            return _DarkMode!!
        }
        _DarkMode = ImageVector.Builder(
            name = "DarkMode",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 840f)
                quadTo(330f, 840f, 225f, 735f)
                quadTo(120f, 630f, 120f, 480f)
                quadTo(120f, 345f, 199.5f, 251f)
                quadTo(279f, 157f, 408f, 130f)
                quadTo(428f, 125f, 442f, 129f)
                quadTo(456f, 133f, 464f, 144f)
                quadTo(472f, 154f, 471.5f, 169f)
                quadTo(471f, 184f, 463f, 204f)
                quadTo(454f, 227f, 449f, 251f)
                quadTo(444f, 275f, 444f, 300f)
                quadTo(444f, 390f, 507f, 453f)
                quadTo(570f, 516f, 660f, 516f)
                quadTo(685f, 516f, 708.5f, 511.5f)
                quadTo(732f, 507f, 754f, 499f)
                quadTo(776f, 491f, 792f, 492f)
                quadTo(808f, 493f, 818f, 501f)
                quadTo(828f, 509f, 831f, 524f)
                quadTo(834f, 539f, 829f, 560f)
                quadTo(802f, 681f, 708f, 760.5f)
                quadTo(614f, 840f, 480f, 840f)
                close()
                moveTo(480f, 780f)
                quadTo(589f, 780f, 670f, 712.5f)
                quadTo(751f, 645f, 771f, 554f)
                quadTo(746f, 565f, 717.5f, 570.5f)
                quadTo(689f, 576f, 660f, 576f)
                quadTo(545f, 576f, 464.5f, 495.5f)
                quadTo(384f, 415f, 384f, 300f)
                quadTo(384f, 276f, 389f, 248.5f)
                quadTo(394f, 221f, 407f, 186f)
                quadTo(309f, 213f, 244.5f, 295.5f)
                quadTo(180f, 378f, 180f, 480f)
                quadTo(180f, 605f, 267.5f, 692.5f)
                quadTo(355f, 780f, 480f, 780f)
                close()
                moveTo(476f, 483f)
                close()
            }
        }.build()
        return _DarkMode!!
    }

@Suppress("ObjectPropertyName")
private var _DarkMode: ImageVector? = null
