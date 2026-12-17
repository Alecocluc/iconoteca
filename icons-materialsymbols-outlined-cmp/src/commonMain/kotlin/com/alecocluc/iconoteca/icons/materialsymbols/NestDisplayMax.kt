package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NestDisplayMax: ImageVector
    get() {
        if (_NestDisplayMax != null) {
            return _NestDisplayMax!!
        }
        _NestDisplayMax = ImageVector.Builder(
            name = "NestDisplayMax",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(501.5f, 381.32f)
                quadTo(510f, 372.65f, 510f, 359.82f)
                quadTo(510f, 347f, 501.32f, 338.5f)
                quadTo(492.65f, 330f, 479.82f, 330f)
                quadTo(467f, 330f, 458.5f, 338.68f)
                quadTo(450f, 347.35f, 450f, 360.18f)
                quadTo(450f, 373f, 458.68f, 381.5f)
                quadTo(467.35f, 390f, 480.18f, 390f)
                quadTo(493f, 390f, 501.5f, 381.32f)
                close()
                moveTo(480f, 760f)
                quadTo(381f, 760f, 310.5f, 746.5f)
                quadTo(240f, 733f, 240f, 714f)
                lineTo(240f, 680f)
                lineTo(145f, 680f)
                quadTo(118.86f, 680f, 100.93f, 660.5f)
                quadTo(83f, 641f, 85f, 615f)
                lineTo(116f, 255f)
                quadTo(118f, 232f, 134.81f, 216f)
                quadTo(151.62f, 200f, 175f, 200f)
                lineTo(785f, 200f)
                quadTo(808.38f, 200f, 825.19f, 216f)
                quadTo(842f, 232f, 844f, 255f)
                lineTo(875f, 615f)
                quadTo(877f, 641f, 859.07f, 660.5f)
                quadTo(841.14f, 680f, 815f, 680f)
                lineTo(720f, 680f)
                lineTo(720f, 714f)
                quadTo(720f, 733f, 649.5f, 746.5f)
                quadTo(579f, 760f, 480f, 760f)
                close()
                moveTo(145f, 620f)
                lineTo(815f, 620f)
                lineTo(785f, 260f)
                lineTo(175f, 260f)
                lineTo(145f, 620f)
                close()
                moveTo(480f, 440f)
                close()
            }
        }.build()
        return _NestDisplayMax!!
    }

@Suppress("ObjectPropertyName")
private var _NestDisplayMax: ImageVector? = null
