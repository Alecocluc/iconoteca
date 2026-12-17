package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NestAudio: ImageVector
    get() {
        if (_NestAudio != null) {
            return _NestAudio!!
        }
        _NestAudio = ImageVector.Builder(
            name = "NestAudio",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 840f)
                quadTo(294f, 840f, 247f, 793f)
                quadTo(200f, 746f, 200f, 680f)
                lineTo(200f, 320f)
                quadTo(200f, 237f, 258.5f, 178.5f)
                quadTo(317f, 120f, 400f, 120f)
                lineTo(560f, 120f)
                quadTo(643f, 120f, 701.5f, 178.5f)
                quadTo(760f, 237f, 760f, 320f)
                lineTo(760f, 680f)
                quadTo(760f, 746f, 713f, 793f)
                quadTo(666f, 840f, 600f, 840f)
                lineTo(360f, 840f)
                close()
                moveTo(360.5f, 510f)
                quadTo(373f, 510f, 381.5f, 501f)
                quadTo(390f, 492f, 390f, 479.5f)
                quadTo(390f, 467f, 381.38f, 458.5f)
                quadTo(372.75f, 450f, 360f, 450f)
                quadTo(348f, 450f, 339f, 458.62f)
                quadTo(330f, 467.25f, 330f, 480f)
                quadTo(330f, 492f, 339f, 501f)
                quadTo(348f, 510f, 360.5f, 510f)
                close()
                moveTo(480.5f, 510f)
                quadTo(493f, 510f, 501.5f, 501f)
                quadTo(510f, 492f, 510f, 479.5f)
                quadTo(510f, 467f, 501.38f, 458.5f)
                quadTo(492.75f, 450f, 480f, 450f)
                quadTo(468f, 450f, 459f, 458.62f)
                quadTo(450f, 467.25f, 450f, 480f)
                quadTo(450f, 492f, 459f, 501f)
                quadTo(468f, 510f, 480.5f, 510f)
                close()
                moveTo(600.5f, 510f)
                quadTo(613f, 510f, 621.5f, 501f)
                quadTo(630f, 492f, 630f, 479.5f)
                quadTo(630f, 467f, 621.38f, 458.5f)
                quadTo(612.75f, 450f, 600f, 450f)
                quadTo(588f, 450f, 579f, 458.62f)
                quadTo(570f, 467.25f, 570f, 480f)
                quadTo(570f, 492f, 579f, 501f)
                quadTo(588f, 510f, 600.5f, 510f)
                close()
            }
        }.build()
        return _NestAudio!!
    }

@Suppress("ObjectPropertyName")
private var _NestAudio: ImageVector? = null
