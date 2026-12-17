package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Grass: ImageVector
    get() {
        if (_Grass != null) {
            return _Grass!!
        }
        _Grass = ImageVector.Builder(
            name = "Grass",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 740f)
                lineTo(320f, 740f)
                quadTo(300f, 649f, 232.5f, 580.5f)
                quadTo(165f, 512f, 80f, 490f)
                quadTo(100f, 485f, 119.5f, 482.5f)
                quadTo(139f, 480f, 160f, 480f)
                quadTo(294f, 480f, 387f, 573f)
                quadTo(480f, 666f, 480f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(540f, 800f)
                quadTo(540f, 758f, 532f, 726.5f)
                quadTo(524f, 695f, 512f, 664f)
                quadTo(552f, 576f, 632f, 528f)
                quadTo(712f, 480f, 800f, 480f)
                quadTo(821f, 480f, 840.5f, 482.5f)
                quadTo(860f, 485f, 880f, 490f)
                quadTo(795f, 512f, 726f, 581.5f)
                quadTo(657f, 651f, 640f, 740f)
                lineTo(880f, 740f)
                lineTo(880f, 800f)
                lineTo(540f, 800f)
                close()
                moveTo(482f, 607f)
                quadTo(473f, 531f, 495f, 465f)
                quadTo(517f, 399f, 559.5f, 350f)
                quadTo(602f, 301f, 662f, 272f)
                quadTo(722f, 243f, 789f, 241f)
                quadTo(733f, 276f, 683.5f, 336.5f)
                quadTo(634f, 397f, 621f, 466f)
                quadTo(577f, 487f, 541f, 524.5f)
                quadTo(505f, 562f, 482f, 607f)
                close()
                moveTo(421f, 531f)
                quadTo(405f, 516f, 386f, 501f)
                quadTo(367f, 486f, 354f, 478f)
                quadTo(357f, 466f, 358.5f, 451.5f)
                quadTo(360f, 437f, 360f, 428f)
                quadTo(360f, 352f, 336f, 284f)
                quadTo(312f, 216f, 268f, 160f)
                quadTo(338f, 188f, 392f, 248.5f)
                quadTo(446f, 309f, 468f, 387f)
                quadTo(450f, 419f, 437.5f, 456.5f)
                quadTo(425f, 494f, 421f, 531f)
                close()
            }
        }.build()
        return _Grass!!
    }

@Suppress("ObjectPropertyName")
private var _Grass: ImageVector? = null
