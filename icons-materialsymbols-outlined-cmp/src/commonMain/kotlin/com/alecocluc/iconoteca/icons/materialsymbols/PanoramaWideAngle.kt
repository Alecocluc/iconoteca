package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PanoramaWideAngle: ImageVector
    get() {
        if (_PanoramaWideAngle != null) {
            return _PanoramaWideAngle!!
        }
        _PanoramaWideAngle = ImageVector.Builder(
            name = "PanoramaWideAngle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(298.5f, 791.5f)
                quadTo(208f, 783f, 120f, 760f)
                quadTo(99f, 691f, 89.5f, 621.5f)
                quadTo(80f, 552f, 80f, 480f)
                quadTo(80f, 408f, 89.5f, 338.5f)
                quadTo(99f, 269f, 120f, 200f)
                quadTo(199f, 180f, 288f, 170f)
                quadTo(377f, 160f, 480f, 160f)
                quadTo(583f, 160f, 672f, 170f)
                quadTo(761f, 180f, 840f, 200f)
                quadTo(861f, 269f, 870.5f, 338.5f)
                quadTo(880f, 408f, 880f, 480f)
                quadTo(880f, 552f, 870f, 621.5f)
                quadTo(860f, 691f, 840f, 760f)
                quadTo(752f, 783f, 661.5f, 791.5f)
                quadTo(571f, 800f, 480f, 800f)
                quadTo(389f, 800f, 298.5f, 791.5f)
                close()
                moveTo(480f, 480f)
                close()
                moveTo(637f, 733.5f)
                quadTo(714f, 727f, 792f, 710f)
                quadTo(806f, 654f, 813f, 596f)
                quadTo(820f, 538f, 820f, 480f)
                quadTo(820f, 422f, 813f, 364f)
                quadTo(806f, 306f, 792f, 250f)
                quadTo(723f, 235f, 646f, 227.5f)
                quadTo(569f, 220f, 480f, 220f)
                quadTo(391f, 220f, 314f, 227.5f)
                quadTo(237f, 235f, 168f, 250f)
                quadTo(154f, 306f, 147f, 364f)
                quadTo(140f, 422f, 140f, 480f)
                quadTo(140f, 538f, 147f, 596f)
                quadTo(154f, 654f, 168f, 710f)
                quadTo(246f, 727f, 323f, 733.5f)
                quadTo(400f, 740f, 480f, 740f)
                quadTo(560f, 740f, 637f, 733.5f)
                close()
            }
        }.build()
        return _PanoramaWideAngle!!
    }

@Suppress("ObjectPropertyName")
private var _PanoramaWideAngle: ImageVector? = null
