package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Texture: ImageVector
    get() {
        if (_Texture != null) {
            return _Texture!!
        }
        _Texture = ImageVector.Builder(
            name = "Texture",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 830f)
                quadTo(442f, 822f, 440.5f, 810f)
                quadTo(439f, 798f, 450f, 787f)
                lineTo(788f, 449f)
                quadTo(799f, 438f, 811f, 439.5f)
                quadTo(823f, 441f, 831f, 449f)
                quadTo(840f, 458f, 840f, 470.5f)
                quadTo(840f, 483f, 831f, 492f)
                lineTo(493f, 830f)
                quadTo(483f, 840f, 471.5f, 840f)
                quadTo(460f, 840f, 450f, 830f)
                close()
                moveTo(754f, 840f)
                quadTo(744f, 840f, 740.5f, 830.5f)
                quadTo(737f, 821f, 744f, 814f)
                lineTo(814f, 744f)
                quadTo(821f, 737f, 830.5f, 740.5f)
                quadTo(840f, 744f, 840f, 754f)
                lineTo(840f, 810f)
                quadTo(840f, 823f, 831.5f, 831.5f)
                quadTo(823f, 840f, 810f, 840f)
                lineTo(754f, 840f)
                close()
                moveTo(129f, 829f)
                quadTo(121f, 821f, 119.5f, 809f)
                quadTo(118f, 797f, 129f, 786f)
                lineTo(788f, 130f)
                quadTo(799f, 119f, 811f, 120.5f)
                quadTo(823f, 122f, 831f, 130f)
                quadTo(839f, 138f, 840.5f, 150f)
                quadTo(842f, 162f, 831f, 173f)
                lineTo(172f, 829f)
                quadTo(161f, 840f, 149f, 838.5f)
                quadTo(137f, 837f, 129f, 829f)
                close()
                moveTo(129f, 510f)
                quadTo(121f, 502f, 119.5f, 490f)
                quadTo(118f, 478f, 129f, 467f)
                lineTo(467f, 129f)
                quadTo(478f, 118f, 490f, 119.5f)
                quadTo(502f, 121f, 510f, 129f)
                quadTo(518f, 137f, 519.5f, 149f)
                quadTo(521f, 161f, 510f, 172f)
                lineTo(172f, 510f)
                quadTo(161f, 521f, 149f, 519.5f)
                quadTo(137f, 518f, 129f, 510f)
                close()
                moveTo(120f, 206f)
                lineTo(120f, 150f)
                quadTo(120f, 137f, 128.5f, 128.5f)
                quadTo(137f, 120f, 150f, 120f)
                lineTo(206f, 120f)
                quadTo(216f, 120f, 219.5f, 129.5f)
                quadTo(223f, 139f, 216f, 146f)
                lineTo(146f, 216f)
                quadTo(139f, 223f, 129.5f, 219.5f)
                quadTo(120f, 216f, 120f, 206f)
                close()
            }
        }.build()
        return _Texture!!
    }

@Suppress("ObjectPropertyName")
private var _Texture: ImageVector? = null
