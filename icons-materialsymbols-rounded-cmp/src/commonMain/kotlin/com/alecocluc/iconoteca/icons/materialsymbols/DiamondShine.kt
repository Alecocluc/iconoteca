package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.DiamondShine: ImageVector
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
                moveTo(440f, 839f)
                lineTo(162f, 565f)
                quadTo(145f, 548f, 144f, 525.5f)
                quadTo(143f, 503f, 158f, 485f)
                lineTo(302f, 309f)
                quadTo(310f, 298.38f, 322f, 292.69f)
                quadTo(334f, 287f, 348f, 287f)
                lineTo(615f, 287f)
                quadTo(629f, 287f, 641f, 292.69f)
                quadTo(653f, 298.38f, 661f, 309f)
                lineTo(806f, 485f)
                quadTo(821f, 503f, 820f, 526f)
                quadTo(819f, 549f, 802f, 566f)
                lineTo(524f, 839f)
                quadTo(506.69f, 856f, 481.84f, 856f)
                quadTo(457f, 856f, 440f, 839f)
                close()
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
                moveTo(503.5f, 88.62f)
                quadTo(512f, 97.25f, 512f, 110f)
                lineTo(512f, 151f)
                quadTo(512f, 163.75f, 503.32f, 172.37f)
                quadTo(494.65f, 181f, 481.82f, 181f)
                quadTo(469f, 181f, 460.5f, 172.37f)
                quadTo(452f, 163.75f, 452f, 151f)
                lineTo(452f, 110f)
                quadTo(452f, 97.25f, 460.68f, 88.62f)
                quadTo(469.35f, 80f, 482.18f, 80f)
                quadTo(495f, 80f, 503.5f, 88.62f)
                close()
                moveTo(838.87f, 167.21f)
                quadTo(848f, 176.43f, 847.5f, 188.71f)
                quadTo(847f, 201f, 838f, 210f)
                lineTo(809f, 239f)
                quadTo(800f, 247f, 788f, 247f)
                quadTo(776f, 247f, 767f, 238.16f)
                quadTo(758f, 229.32f, 758f, 217.16f)
                quadTo(758f, 205f, 767f, 196f)
                lineTo(796f, 167f)
                quadTo(805.07f, 158f, 817.53f, 158f)
                quadTo(830f, 158f, 838.87f, 167.21f)
                close()
                moveTo(236f, 554f)
                lineTo(482f, 796f)
                lineTo(728f, 554f)
                lineTo(236f, 554f)
                close()
                moveTo(228f, 494f)
                lineTo(736f, 494f)
                lineTo(615f, 347f)
                lineTo(349f, 347f)
                lineTo(228f, 494f)
                close()
            }
        }.build()
        return _DiamondShine!!
    }

@Suppress("ObjectPropertyName")
private var _DiamondShine: ImageVector? = null
