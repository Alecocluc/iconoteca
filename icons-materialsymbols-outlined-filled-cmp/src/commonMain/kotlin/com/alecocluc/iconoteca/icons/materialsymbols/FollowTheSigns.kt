package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FollowTheSigns: ImageVector
    get() {
        if (_FollowTheSigns != null) {
            return _FollowTheSigns!!
        }
        _FollowTheSigns = ImageVector.Builder(
            name = "FollowTheSigns",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(388f, 206f)
                quadTo(358f, 206f, 336.5f, 184.5f)
                quadTo(315f, 163f, 315f, 133f)
                quadTo(315f, 103f, 336.5f, 81.5f)
                quadTo(358f, 60f, 388f, 60f)
                quadTo(418f, 60f, 439.5f, 81.5f)
                quadTo(461f, 103f, 461f, 133f)
                quadTo(461f, 163f, 439.5f, 184.5f)
                quadTo(418f, 206f, 388f, 206f)
                close()
                moveTo(126f, 920f)
                lineTo(243f, 331f)
                lineTo(140f, 377f)
                lineTo(140f, 510f)
                lineTo(80f, 510f)
                lineTo(80f, 337f)
                lineTo(272f, 256f)
                quadTo(302f, 243f, 334f, 249.5f)
                quadTo(366f, 256f, 382f, 281f)
                lineTo(424f, 347f)
                quadTo(454f, 395f, 499.5f, 422.5f)
                quadTo(545f, 450f, 601f, 450f)
                lineTo(601f, 510f)
                quadTo(535f, 510f, 481.5f, 479.5f)
                quadTo(428f, 449f, 384f, 388f)
                lineTo(343f, 544f)
                lineTo(435f, 627f)
                lineTo(435f, 920f)
                lineTo(375f, 920f)
                lineTo(375f, 680f)
                lineTo(267f, 582f)
                lineTo(188f, 920f)
                lineTo(126f, 920f)
                close()
                moveTo(680f, 920f)
                lineTo(680f, 355f)
                lineTo(530f, 355f)
                lineTo(530f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 355f)
                lineTo(730f, 355f)
                lineTo(730f, 920f)
                lineTo(680f, 920f)
                close()
                moveTo(723f, 310f)
                lineTo(815f, 218f)
                lineTo(723f, 126f)
                lineTo(687f, 162f)
                lineTo(718f, 193f)
                lineTo(587f, 193f)
                lineTo(587f, 243f)
                lineTo(718f, 243f)
                lineTo(687f, 274f)
                lineTo(723f, 310f)
                close()
            }
        }.build()
        return _FollowTheSigns!!
    }

@Suppress("ObjectPropertyName")
private var _FollowTheSigns: ImageVector? = null
