package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SyncSavedLocally: ImageVector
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
                moveTo(437f, 463f)
                lineTo(373f, 399f)
                quadTo(364f, 390f, 352f, 390.5f)
                quadTo(340f, 391f, 331f, 400f)
                quadTo(322f, 409f, 322f, 421f)
                quadTo(322f, 433f, 331f, 442f)
                lineTo(416f, 527f)
                quadTo(425f, 536f, 437f, 536f)
                quadTo(449f, 536f, 458f, 527f)
                lineTo(640f, 357f)
                quadTo(640f, 346f, 638f, 334.5f)
                quadTo(636f, 323f, 628f, 315f)
                quadTo(619f, 306f, 606.5f, 306f)
                quadTo(594f, 306f, 585f, 315f)
                lineTo(437f, 463f)
                close()
                moveTo(40f, 840f)
                lineTo(40f, 780f)
                lineTo(890f, 780f)
                quadTo(903f, 780f, 911.5f, 788.5f)
                quadTo(920f, 797f, 920f, 810f)
                quadTo(920f, 823f, 911.5f, 831.5f)
                quadTo(903f, 840f, 890f, 840f)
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
            }
        }.build()
        return _SyncSavedLocally!!
    }

@Suppress("ObjectPropertyName")
private var _SyncSavedLocally: ImageVector? = null
