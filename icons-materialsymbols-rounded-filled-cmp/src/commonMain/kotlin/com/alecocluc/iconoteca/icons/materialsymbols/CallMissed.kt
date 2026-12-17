package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CallMissed: ImageVector
    get() {
        if (_CallMissed != null) {
            return _CallMissed!!
        }
        _CallMissed = ImageVector.Builder(
            name = "CallMissed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 389f)
                lineTo(180f, 571f)
                quadTo(180f, 583.75f, 171.32f, 592.37f)
                quadTo(162.65f, 601f, 149.82f, 601f)
                quadTo(137f, 601f, 128.5f, 592.37f)
                quadTo(120f, 583.75f, 120f, 571f)
                lineTo(120f, 313f)
                quadTo(120f, 300.25f, 128.63f, 291.62f)
                quadTo(137.25f, 283f, 150f, 283f)
                lineTo(401f, 283f)
                quadTo(413.75f, 283f, 422.38f, 291.68f)
                quadTo(431f, 300.35f, 431f, 313.18f)
                quadTo(431f, 326f, 422.38f, 334.5f)
                quadTo(413.75f, 343f, 401f, 343f)
                lineTo(219f, 343f)
                lineTo(485f, 609f)
                lineTo(778f, 316f)
                quadTo(787f, 307f, 799f, 307.5f)
                quadTo(811f, 308f, 820.39f, 317f)
                quadTo(829f, 326f, 829f, 338f)
                quadTo(829f, 350f, 820f, 359f)
                lineTo(527f, 652f)
                quadTo(518f, 661f, 507f, 665f)
                quadTo(496f, 669f, 485f, 669f)
                quadTo(474f, 669f, 463f, 665f)
                quadTo(452f, 661f, 443f, 652f)
                lineTo(180f, 389f)
                close()
            }
        }.build()
        return _CallMissed!!
    }

@Suppress("ObjectPropertyName")
private var _CallMissed: ImageVector? = null
