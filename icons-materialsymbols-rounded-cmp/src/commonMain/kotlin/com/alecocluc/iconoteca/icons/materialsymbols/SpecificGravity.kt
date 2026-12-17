package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SpecificGravity: ImageVector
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
                moveTo(262f, 880f)
                quadTo(238.75f, 880f, 221.5f, 865.07f)
                quadTo(204.25f, 850.14f, 202f, 827f)
                lineTo(124f, 113f)
                quadTo(122f, 99.5f, 130.5f, 89.75f)
                quadTo(139f, 80f, 153f, 80f)
                lineTo(807f, 80f)
                quadTo(821f, 80f, 829.5f, 89.75f)
                quadTo(838f, 99.5f, 836f, 113f)
                lineTo(758f, 827f)
                quadTo(755.75f, 850.14f, 738.5f, 865.07f)
                quadTo(721.25f, 880f, 698f, 880f)
                lineTo(262f, 880f)
                close()
                moveTo(207.84f, 330f)
                lineTo(378f, 330f)
                quadTo(398.44f, 311f, 424.72f, 300.5f)
                quadTo(451f, 290f, 480f, 290f)
                quadTo(509f, 290f, 535.28f, 300.5f)
                quadTo(561.56f, 311f, 582f, 330f)
                lineTo(752f, 330f)
                lineTo(773f, 140f)
                lineTo(187f, 140f)
                lineTo(207.84f, 330f)
                close()
                moveTo(480f, 530f)
                quadTo(518f, 530f, 544f, 503.56f)
                quadTo(570f, 477.12f, 570f, 440f)
                quadTo(570f, 402f, 544f, 376f)
                quadTo(518f, 350f, 480.5f, 350f)
                quadTo(443f, 350f, 416.5f, 376f)
                quadTo(390f, 402f, 390f, 439.5f)
                quadTo(390f, 477f, 416.44f, 503.5f)
                quadTo(442.88f, 530f, 480f, 530f)
                close()
                moveTo(214f, 390f)
                lineTo(261.96f, 820f)
                lineTo(698f, 820f)
                lineTo(745f, 390f)
                lineTo(621f, 390f)
                quadTo(626f, 402f, 628f, 414.03f)
                quadTo(630f, 426.07f, 630f, 440f)
                quadTo(630f, 503f, 586.5f, 546.5f)
                quadTo(543f, 590f, 480f, 590f)
                quadTo(417f, 590f, 373.5f, 546.5f)
                quadTo(330f, 503f, 330f, 440f)
                quadTo(330f, 426.07f, 332f, 414.03f)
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
