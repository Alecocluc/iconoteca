package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ScreenShare: ImageVector
    get() {
        if (_ScreenShare != null) {
            return _ScreenShare!!
        }
        _ScreenShare = ImageVector.Builder(
            name = "ScreenShare",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(449f, 427f)
                lineTo(530f, 427f)
                lineTo(530f, 479f)
                quadTo(530f, 484.25f, 534.5f, 486.12f)
                quadTo(539f, 488f, 543.25f, 483.75f)
                lineTo(618.9f, 408.1f)
                quadTo(624f, 403f, 624f, 396.82f)
                quadTo(624f, 390.64f, 619f, 386f)
                lineTo(543.26f, 310.26f)
                quadTo(539f, 306f, 534.5f, 307.87f)
                quadTo(530f, 309.75f, 530f, 315f)
                lineTo(530f, 367f)
                lineTo(449f, 367f)
                quadTo(400.67f, 367f, 366.83f, 400.83f)
                quadTo(333f, 434.67f, 333f, 483f)
                lineTo(333f, 543f)
                quadTo(333f, 555.75f, 341.68f, 564.37f)
                quadTo(350.35f, 573f, 363.18f, 573f)
                quadTo(376f, 573f, 384.5f, 564.37f)
                quadTo(393f, 555.75f, 393f, 543f)
                lineTo(393f, 483f)
                quadTo(393f, 459.2f, 409.1f, 443.1f)
                quadTo(425.2f, 427f, 449f, 427f)
                close()
                moveTo(70f, 840f)
                quadTo(57.25f, 840f, 48.63f, 831.32f)
                quadTo(40f, 822.65f, 40f, 809.82f)
                quadTo(40f, 797f, 48.63f, 788.5f)
                quadTo(57.25f, 780f, 70f, 780f)
                lineTo(890f, 780f)
                quadTo(902.75f, 780f, 911.38f, 788.68f)
                quadTo(920f, 797.35f, 920f, 810.18f)
                quadTo(920f, 823f, 911.38f, 831.5f)
                quadTo(902.75f, 840f, 890f, 840f)
                lineTo(70f, 840f)
                close()
                moveTo(140f, 720f)
                quadTo(116f, 720f, 98f, 702f)
                quadTo(80f, 684f, 80f, 660f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(140f, 720f)
                close()
                moveTo(140f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 660f)
                close()
                moveTo(140f, 660f)
                lineTo(140f, 180f)
                lineTo(140f, 660f)
                close()
            }
        }.build()
        return _ScreenShare!!
    }

@Suppress("ObjectPropertyName")
private var _ScreenShare: ImageVector? = null
