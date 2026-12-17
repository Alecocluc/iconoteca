package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NotificationsOff: ImageVector
    get() {
        if (_NotificationsOff != null) {
            return _NotificationsOff!!
        }
        _NotificationsOff = ImageVector.Builder(
            name = "NotificationsOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 760f)
                lineTo(160f, 700f)
                lineTo(240f, 700f)
                lineTo(240f, 396f)
                quadTo(240f, 363f, 248.25f, 331f)
                quadTo(256.5f, 299f, 273f, 270f)
                lineTo(318f, 315f)
                quadTo(309f, 334f, 304.5f, 354.46f)
                quadTo(300f, 374.92f, 300f, 396f)
                lineTo(300f, 700f)
                lineTo(619f, 700f)
                lineTo(75f, 155f)
                lineTo(117f, 113f)
                lineTo(843f, 840f)
                lineTo(801f, 882f)
                lineTo(679f, 760f)
                lineTo(160f, 760f)
                close()
                moveTo(720f, 631f)
                lineTo(660f, 571f)
                lineTo(660f, 396f)
                quadTo(660f, 321f, 607.5f, 268.5f)
                quadTo(555f, 216f, 480f, 216f)
                quadTo(444.86f, 216f, 412.43f, 229f)
                quadTo(380f, 242f, 356f, 267f)
                lineTo(310f, 222f)
                quadTo(333f, 199f, 360.5f, 184f)
                quadTo(388f, 169f, 420f, 162f)
                lineTo(420f, 140f)
                quadTo(420f, 115f, 437.5f, 97.5f)
                quadTo(455f, 80f, 480f, 80f)
                quadTo(505f, 80f, 522.5f, 97.5f)
                quadTo(540f, 115f, 540f, 140f)
                lineTo(540f, 162f)
                quadTo(621f, 179f, 670.5f, 245.5f)
                quadTo(720f, 312f, 720f, 396f)
                lineTo(720f, 631f)
                close()
                moveTo(460f, 540f)
                close()
                moveTo(480f, 880f)
                quadTo(447f, 880f, 423.5f, 856.5f)
                quadTo(400f, 833f, 400f, 800f)
                lineTo(560f, 800f)
                quadTo(560f, 833f, 536.5f, 856.5f)
                quadTo(513f, 880f, 480f, 880f)
                close()
                moveTo(508f, 419f)
                close()
            }
        }.build()
        return _NotificationsOff!!
    }

@Suppress("ObjectPropertyName")
private var _NotificationsOff: ImageVector? = null
