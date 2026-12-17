package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Villa: ImageVector
    get() {
        if (_Villa != null) {
            return _Villa!!
        }
        _Villa = ImageVector.Builder(
            name = "Villa",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(370f, 840f)
                lineTo(370f, 540f)
                quadTo(370f, 515.25f, 387.63f, 497.62f)
                quadTo(405.25f, 480f, 430f, 480f)
                lineTo(720f, 480f)
                quadTo(720f, 455f, 737.68f, 437.5f)
                quadTo(755.35f, 420f, 780.18f, 420f)
                quadTo(805f, 420f, 822.5f, 437.62f)
                quadTo(840f, 455.25f, 840f, 480f)
                lineTo(840f, 840f)
                lineTo(635f, 840f)
                lineTo(635f, 700f)
                quadTo(635f, 687.25f, 626.32f, 678.62f)
                quadTo(617.65f, 670f, 604.82f, 670f)
                quadTo(592f, 670f, 583.5f, 678.62f)
                quadTo(575f, 687.25f, 575f, 700f)
                lineTo(575f, 840f)
                lineTo(370f, 840f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 359f)
                quadTo(120f, 340.33f, 130.43f, 325.03f)
                quadTo(140.86f, 309.72f, 158f, 303f)
                lineTo(594f, 136f)
                quadTo(609f, 130f, 622f, 139.07f)
                quadTo(635f, 148.13f, 635f, 164f)
                lineTo(635f, 420f)
                lineTo(400f, 420f)
                quadTo(362.5f, 420f, 336.25f, 446.25f)
                quadTo(310f, 472.5f, 310f, 510f)
                lineTo(310f, 840f)
                lineTo(120f, 840f)
                close()
            }
        }.build()
        return _Villa!!
    }

@Suppress("ObjectPropertyName")
private var _Villa: ImageVector? = null
