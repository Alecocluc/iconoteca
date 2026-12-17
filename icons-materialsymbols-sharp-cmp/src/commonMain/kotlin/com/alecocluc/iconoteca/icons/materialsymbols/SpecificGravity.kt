package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SpecificGravity: ImageVector
    get() {
        if (_SpecificGravity != null) {
            return _SpecificGravity!!
        }
        _SpecificGravity = ImageVector.Builder(
            name = "SpecificGravity",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 880f)
                lineTo(120f, 80f)
                lineTo(840f, 80f)
                lineTo(752f, 880f)
                lineTo(208f, 880f)
                close()
                moveTo(208f, 330f)
                lineTo(378f, 330f)
                quadTo(398f, 311f, 424.5f, 300.5f)
                quadTo(451f, 290f, 480f, 290f)
                quadTo(509f, 290f, 535.5f, 300.5f)
                quadTo(562f, 311f, 582f, 330f)
                lineTo(752f, 330f)
                lineTo(773f, 140f)
                lineTo(187f, 140f)
                lineTo(208f, 330f)
                close()
                moveTo(480f, 530f)
                quadTo(518f, 530f, 544f, 503.5f)
                quadTo(570f, 477f, 570f, 440f)
                quadTo(570f, 402f, 544f, 376f)
                quadTo(518f, 350f, 480f, 350f)
                quadTo(443f, 350f, 416.5f, 376f)
                quadTo(390f, 402f, 390f, 440f)
                quadTo(390f, 477f, 416.5f, 503.5f)
                quadTo(443f, 530f, 480f, 530f)
                close()
                moveTo(214f, 390f)
                lineTo(262f, 820f)
                lineTo(698f, 820f)
                lineTo(745f, 390f)
                lineTo(621f, 390f)
                quadTo(626f, 402f, 628f, 414f)
                quadTo(630f, 426f, 630f, 440f)
                quadTo(630f, 503f, 586.5f, 546.5f)
                quadTo(543f, 590f, 480f, 590f)
                quadTo(417f, 590f, 373.5f, 546.5f)
                quadTo(330f, 503f, 330f, 440f)
                quadTo(330f, 426f, 332f, 414f)
                quadTo(334f, 402f, 339f, 390f)
                lineTo(214f, 390f)
                close()
                moveTo(262f, 820f)
                lineTo(339f, 820f)
                lineTo(330f, 820f)
                lineTo(630f, 820f)
                lineTo(621f, 820f)
                lineTo(698f, 820f)
                lineTo(262f, 820f)
                close()
            }
        }.build()
        return _SpecificGravity!!
    }

@Suppress("ObjectPropertyName")
private var _SpecificGravity: ImageVector? = null
