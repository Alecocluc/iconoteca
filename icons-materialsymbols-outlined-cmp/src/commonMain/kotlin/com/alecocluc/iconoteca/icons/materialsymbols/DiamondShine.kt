package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.DiamondShine: ImageVector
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
                moveTo(482f, 880f)
                lineTo(123f, 527f)
                lineTo(320f, 287f)
                lineTo(643f, 287f)
                lineTo(841f, 527f)
                lineTo(482f, 880f)
                close()
                moveTo(173f, 259f)
                lineTo(101f, 189f)
                lineTo(144f, 145f)
                lineTo(215f, 217f)
                lineTo(173f, 259f)
                close()
                moveTo(452f, 181f)
                lineTo(452f, 80f)
                lineTo(512f, 80f)
                lineTo(512f, 181f)
                lineTo(452f, 181f)
                close()
                moveTo(788f, 259f)
                lineTo(746f, 217f)
                lineTo(818f, 145f)
                lineTo(860f, 189f)
                lineTo(788f, 259f)
                close()
                moveTo(482f, 796f)
                lineTo(728f, 554f)
                lineTo(236f, 554f)
                lineTo(482f, 796f)
                close()
                moveTo(349f, 347f)
                lineTo(228f, 494f)
                lineTo(736f, 494f)
                lineTo(615f, 347f)
                lineTo(349f, 347f)
                close()
            }
        }.build()
        return _DiamondShine!!
    }

@Suppress("ObjectPropertyName")
private var _DiamondShine: ImageVector? = null
