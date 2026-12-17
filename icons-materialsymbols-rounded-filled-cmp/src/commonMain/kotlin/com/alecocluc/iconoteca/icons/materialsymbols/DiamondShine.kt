package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.DiamondShine: ImageVector
    get() {
        if (_DiamondShine != null) {
            return _DiamondShine!!
        }
        _DiamondShine = ImageVector.Builder(
            name = "DiamondShine",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(122f, 167f)
                quadTo(131f, 158f, 144f, 158f)
                quadTo(157f, 158f, 166f, 167f)
                lineTo(194f, 196f)
                quadTo(202f, 205f, 202.5f, 217f)
                quadTo(203f, 229f, 194f, 238f)
                quadTo(186f, 246f, 173.5f, 246.5f)
                quadTo(161f, 247f, 152f, 239f)
                lineTo(123f, 210f)
                quadTo(114f, 201f, 113.5f, 188.5f)
                quadTo(113f, 176f, 122f, 167f)
                close()
                moveTo(503.5f, 88.5f)
                quadTo(512f, 97f, 512f, 110f)
                lineTo(512f, 151f)
                quadTo(512f, 164f, 503.5f, 172.5f)
                quadTo(495f, 181f, 482f, 181f)
                quadTo(469f, 181f, 460.5f, 172.5f)
                quadTo(452f, 164f, 452f, 151f)
                lineTo(452f, 110f)
                quadTo(452f, 97f, 460.5f, 88.5f)
                quadTo(469f, 80f, 482f, 80f)
                quadTo(495f, 80f, 503.5f, 88.5f)
                close()
                moveTo(839f, 167f)
                quadTo(848f, 176f, 847.5f, 188.5f)
                quadTo(847f, 201f, 838f, 210f)
                lineTo(809f, 239f)
                quadTo(800f, 247f, 788f, 247f)
                quadTo(776f, 247f, 767f, 238f)
                quadTo(758f, 229f, 758f, 217f)
                quadTo(758f, 205f, 767f, 196f)
                lineTo(796f, 167f)
                quadTo(805f, 158f, 817.5f, 158f)
                quadTo(830f, 158f, 839f, 167f)
                close()
                moveTo(187f, 554f)
                lineTo(777f, 554f)
                quadTo(787f, 554f, 791f, 563.5f)
                quadTo(795f, 573f, 787f, 580f)
                lineTo(524f, 839f)
                quadTo(507f, 856f, 482f, 856f)
                quadTo(457f, 856f, 440f, 839f)
                lineTo(177f, 580f)
                quadTo(169f, 573f, 173f, 563.5f)
                quadTo(177f, 554f, 187f, 554f)
                close()
                moveTo(170f, 469f)
                lineTo(302f, 309f)
                quadTo(310f, 298f, 322f, 292.5f)
                quadTo(334f, 287f, 348f, 287f)
                lineTo(615f, 287f)
                quadTo(629f, 287f, 641f, 292.5f)
                quadTo(653f, 298f, 661f, 309f)
                lineTo(794f, 469f)
                quadTo(800f, 477f, 796f, 485.5f)
                quadTo(792f, 494f, 782f, 494f)
                lineTo(182f, 494f)
                quadTo(172f, 494f, 168f, 485.5f)
                quadTo(164f, 477f, 170f, 469f)
                close()
            }
        }.build()
        return _DiamondShine!!
    }

@Suppress("ObjectPropertyName")
private var _DiamondShine: ImageVector? = null
