package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.PhoneDisabled: ImageVector
    get() {
        if (_PhoneDisabled != null) {
            return _PhoneDisabled!!
        }
        _PhoneDisabled = ImageVector.Builder(
            name = "PhoneDisabled",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(731f, 372f)
                quadTo(751f, 326f, 766f, 272.5f)
                quadTo(781f, 219f, 780f, 180f)
                lineTo(673f, 180f)
                lineTo(650f, 290f)
                lineTo(731f, 372f)
                close()
                moveTo(180f, 780f)
                quadTo(225f, 778f, 273f, 766f)
                quadTo(321f, 754f, 362f, 735f)
                lineTo(283f, 652f)
                lineTo(180f, 673f)
                lineTo(180f, 780f)
                close()
                moveTo(663f, 583f)
                lineTo(620f, 540f)
                quadTo(640f, 516f, 656.5f, 493.5f)
                quadTo(673f, 471f, 701f, 427f)
                lineTo(585f, 309f)
                lineTo(625f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 180f)
                quadTo(841f, 282f, 792.5f, 387f)
                quadTo(744f, 492f, 663f, 583f)
                close()
                moveTo(180f, 840f)
                lineTo(120f, 840f)
                lineTo(120f, 625f)
                lineTo(301f, 586f)
                lineTo(418f, 706f)
                quadTo(438f, 697f, 465f, 678f)
                quadTo(492f, 659f, 535f, 626f)
                lineTo(64f, 154f)
                lineTo(107f, 111f)
                lineTo(856f, 861f)
                lineTo(813f, 903f)
                lineTo(578f, 669f)
                quadTo(471f, 756f, 372.5f, 798f)
                quadTo(274f, 840f, 180f, 840f)
                close()
                moveTo(731f, 372f)
                close()
                moveTo(362f, 735f)
                close()
            }
        }.build()
        return _PhoneDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneDisabled: ImageVector? = null
