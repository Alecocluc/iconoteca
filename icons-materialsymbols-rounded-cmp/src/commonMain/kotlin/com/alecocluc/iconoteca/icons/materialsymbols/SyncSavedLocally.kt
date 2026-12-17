package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SyncSavedLocally: ImageVector
    get() {
        if (_SyncSavedLocally != null) {
            return _SyncSavedLocally!!
        }
        _SyncSavedLocally = ImageVector.Builder(
            name = "SyncSavedLocally",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(438f, 463f)
                lineTo(374f, 399f)
                quadTo(371f, 396f, 359f, 401f)
                quadTo(347f, 406f, 336f, 410f)
                quadTo(325f, 414f, 321.5f, 413.5f)
                quadTo(318f, 413f, 332f, 399f)
                quadTo(323f, 408f, 323f, 420f)
                quadTo(323f, 432f, 332f, 441f)
                lineTo(417f, 526f)
                quadTo(426f, 535f, 438f, 535f)
                quadTo(450f, 535f, 459f, 526f)
                lineTo(640f, 356f)
                quadTo(640f, 345f, 638f, 333.5f)
                quadTo(636f, 322f, 627.95f, 313.87f)
                quadTo(619.16f, 305f, 607.08f, 305f)
                quadTo(595f, 305f, 586f, 314f)
                lineTo(438f, 463f)
                close()
                moveTo(40f, 840f)
                lineTo(40f, 780f)
                lineTo(890f, 780f)
                quadTo(902.75f, 780f, 911.38f, 788.68f)
                quadTo(920f, 797.35f, 920f, 810.18f)
                quadTo(920f, 823f, 911.38f, 831.5f)
                quadTo(902.75f, 840f, 890f, 840f)
                lineTo(40f, 840f)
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
        return _SyncSavedLocally!!
    }

@Suppress("ObjectPropertyName")
private var _SyncSavedLocally: ImageVector? = null
