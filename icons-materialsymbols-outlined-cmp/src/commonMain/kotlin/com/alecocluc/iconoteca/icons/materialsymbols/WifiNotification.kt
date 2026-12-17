package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.WifiNotification: ImageVector
    get() {
        if (_WifiNotification != null) {
            return _WifiNotification!!
        }
        _WifiNotification = ImageVector.Builder(
            name = "WifiNotification",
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
                quadTo(572f, 169f, 599.5f, 184f)
                quadTo(627f, 199f, 650f, 222f)
                quadTo(631.09f, 226.15f, 612.55f, 231.07f)
                quadTo(594f, 236f, 576f, 243f)
                quadTo(554f, 229f, 530.13f, 222.5f)
                quadTo(506.26f, 216f, 480f, 216f)
                quadTo(405f, 216f, 352.5f, 268.5f)
                quadTo(300f, 321f, 300f, 396f)
                lineTo(300f, 700f)
                lineTo(800f, 700f)
                lineTo(800f, 760f)
                lineTo(160f, 760f)
                close()
                moveTo(505f, 458f)
                close()
                moveTo(510f, 416f)
                lineTo(467f, 374f)
                quadTo(511f, 330f, 569.5f, 305f)
                quadTo(628f, 280f, 694f, 280f)
                quadTo(760f, 280f, 818f, 305f)
                quadTo(876f, 330f, 920f, 374f)
                lineTo(877f, 416f)
                quadTo(842f, 381f, 794.5f, 360.5f)
                quadTo(747f, 340f, 693f, 340f)
                quadTo(639f, 340f, 592f, 360.5f)
                quadTo(545f, 381f, 510f, 416f)
                close()
                moveTo(595f, 501f)
                lineTo(552f, 458f)
                quadTo(579f, 431f, 615f, 415.5f)
                quadTo(651f, 400f, 693f, 400f)
                quadTo(735f, 400f, 771.5f, 415.5f)
                quadTo(808f, 431f, 835f, 458f)
                lineTo(792f, 501f)
                quadTo(773f, 481f, 748f, 470.5f)
                quadTo(723f, 460f, 694f, 460f)
                quadTo(665f, 460f, 639.5f, 471f)
                quadTo(614f, 482f, 595f, 501f)
                close()
                moveTo(694f, 600f)
                lineTo(637f, 544f)
                quadTo(648f, 533f, 662.5f, 526.5f)
                quadTo(677f, 520f, 694f, 520f)
                quadTo(711f, 520f, 725f, 526.5f)
                quadTo(739f, 533f, 750f, 544f)
                lineTo(694f, 600f)
                close()
            }
        }.build()
        return _WifiNotification!!
    }

@Suppress("ObjectPropertyName")
private var _WifiNotification: ImageVector? = null
