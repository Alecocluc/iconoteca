package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NotificationSound: ImageVector
    get() {
        if (_NotificationSound != null) {
            return _NotificationSound!!
        }
        _NotificationSound = ImageVector.Builder(
            name = "NotificationSound",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(527f, 458f)
                close()
                moveTo(480f, 880f)
                quadTo(447f, 880f, 423.5f, 856.5f)
                quadTo(400f, 833f, 400f, 800f)
                lineTo(560f, 800f)
                quadTo(560f, 833f, 536.5f, 856.5f)
                quadTo(513f, 880f, 480f, 880f)
                close()
                moveTo(160f, 760f)
                lineTo(160f, 700f)
                lineTo(240f, 700f)
                lineTo(240f, 396f)
                quadTo(240f, 312f, 289.5f, 245.5f)
                quadTo(339f, 179f, 420f, 162f)
                lineTo(420f, 140f)
                quadTo(420f, 115f, 437.5f, 97.5f)
                quadTo(455f, 80f, 480f, 80f)
                quadTo(505f, 80f, 522.5f, 97.5f)
                quadTo(540f, 115f, 540f, 140f)
                lineTo(540f, 162f)
                quadTo(572f, 169f, 599.5f, 184.5f)
                quadTo(627f, 200f, 649f, 222f)
                lineTo(605f, 267f)
                quadTo(581f, 244f, 548.5f, 230f)
                quadTo(516f, 216f, 480f, 216f)
                quadTo(405f, 216f, 352.5f, 268.5f)
                quadTo(300f, 321f, 300f, 396f)
                lineTo(300f, 700f)
                lineTo(800f, 700f)
                lineTo(800f, 760f)
                lineTo(160f, 760f)
                close()
                moveTo(668f, 529f)
                lineTo(627f, 488f)
                quadTo(643f, 472f, 651.5f, 451.5f)
                quadTo(660f, 431f, 660f, 408f)
                quadTo(660f, 385f, 652f, 364f)
                quadTo(644f, 343f, 629f, 328f)
                lineTo(669f, 287f)
                quadTo(694f, 312f, 707f, 343f)
                quadTo(720f, 374f, 720f, 408f)
                quadTo(720f, 441f, 706.5f, 472.5f)
                quadTo(693f, 504f, 668f, 529f)
                close()
                moveTo(712f, 573f)
                quadTo(744f, 544f, 762f, 502f)
                quadTo(780f, 460f, 780f, 409f)
                quadTo(780f, 360f, 762f, 317f)
                quadTo(744f, 274f, 712f, 244f)
                lineTo(756f, 200f)
                quadTo(797f, 241f, 818.5f, 295f)
                quadTo(840f, 349f, 840f, 409f)
                quadTo(840f, 469f, 818.5f, 522.5f)
                quadTo(797f, 576f, 756f, 617f)
                lineTo(712f, 573f)
                close()
            }
        }.build()
        return _NotificationSound!!
    }

@Suppress("ObjectPropertyName")
private var _NotificationSound: ImageVector? = null
