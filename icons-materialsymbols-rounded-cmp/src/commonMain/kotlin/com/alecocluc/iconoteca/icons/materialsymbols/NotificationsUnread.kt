package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.NotificationsUnread: ImageVector
    get() {
        if (_NotificationsUnread != null) {
            return _NotificationsUnread!!
        }
        _NotificationsUnread = ImageVector.Builder(
            name = "NotificationsUnread",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(447f, 880f, 423.5f, 856.5f)
                quadTo(400f, 833f, 400f, 800f)
                lineTo(560f, 800f)
                quadTo(560f, 833f, 536.5f, 856.5f)
                quadTo(513f, 880f, 480f, 880f)
                close()
                moveTo(480f, 458f)
                close()
                moveTo(190f, 760f)
                quadTo(177.25f, 760f, 168.63f, 751.32f)
                quadTo(160f, 742.65f, 160f, 729.82f)
                quadTo(160f, 717f, 168.63f, 708.5f)
                quadTo(177.25f, 700f, 190f, 700f)
                lineTo(240f, 700f)
                lineTo(240f, 396f)
                quadTo(240f, 312f, 289.5f, 245.5f)
                quadTo(339f, 179f, 420f, 162f)
                lineTo(420f, 140f)
                quadTo(420f, 115f, 437.5f, 97.5f)
                quadTo(455f, 80f, 480f, 80f)
                quadTo(502.92f, 80f, 518.96f, 94.5f)
                quadTo(535f, 109f, 539f, 130f)
                quadTo(527f, 150f, 520f, 172.5f)
                quadTo(513f, 195f, 511f, 219f)
                quadTo(503f, 217f, 495.72f, 216.5f)
                quadTo(488.43f, 216f, 480f, 216f)
                quadTo(405f, 216f, 352.5f, 268.5f)
                quadTo(300f, 321f, 300f, 396f)
                lineTo(300f, 700f)
                lineTo(660f, 700f)
                lineTo(660f, 416f)
                quadTo(675f, 419f, 690f, 420f)
                quadTo(705f, 421f, 720f, 419f)
                lineTo(720f, 700f)
                lineTo(770f, 700f)
                quadTo(782.75f, 700f, 791.38f, 708.68f)
                quadTo(800f, 717.35f, 800f, 730.18f)
                quadTo(800f, 743f, 791.38f, 751.5f)
                quadTo(782.75f, 760f, 770f, 760f)
                lineTo(190f, 760f)
                close()
                moveTo(623f, 307.88f)
                quadTo(591f, 275.76f, 591f, 229.88f)
                quadTo(591f, 184f, 623.12f, 152f)
                quadTo(655.24f, 120f, 701.12f, 120f)
                quadTo(747f, 120f, 779f, 152.12f)
                quadTo(811f, 184.24f, 811f, 230.12f)
                quadTo(811f, 276f, 778.88f, 308f)
                quadTo(746.76f, 340f, 700.88f, 340f)
                quadTo(655f, 340f, 623f, 307.88f)
                close()
            }
        }.build()
        return _NotificationsUnread!!
    }

@Suppress("ObjectPropertyName")
private var _NotificationsUnread: ImageVector? = null
