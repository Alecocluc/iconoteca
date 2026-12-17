package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NotificationAudio: ImageVector
    get() {
        if (_NotificationAudio != null) {
            return _NotificationAudio!!
        }
        _NotificationAudio = ImageVector.Builder(
            name = "NotificationAudio",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 458f)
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
                quadTo(573f, 169f, 601f, 185f)
                quadTo(629f, 201f, 652f, 224f)
                lineTo(642f, 228.36f)
                quadTo(632f, 232.71f, 620f, 238f)
                quadTo(608f, 243.29f, 598f, 247.64f)
                lineTo(588f, 252f)
                quadTo(565f, 235f, 537.5f, 225.5f)
                quadTo(510f, 216f, 480f, 216f)
                quadTo(405f, 216f, 352.5f, 268.5f)
                quadTo(300f, 321f, 300f, 396f)
                lineTo(300f, 700f)
                lineTo(660f, 700f)
                lineTo(660f, 578f)
                lineTo(720f, 578f)
                lineTo(720f, 700f)
                lineTo(800f, 700f)
                lineTo(800f, 760f)
                lineTo(160f, 760f)
                close()
                moveTo(665f, 520f)
                lineTo(665f, 280f)
                lineTo(715f, 280f)
                lineTo(715f, 520f)
                lineTo(665f, 520f)
                close()
                moveTo(565f, 460f)
                lineTo(565f, 340f)
                lineTo(615f, 340f)
                lineTo(615f, 460f)
                lineTo(565f, 460f)
                close()
                moveTo(765f, 460f)
                lineTo(765f, 340f)
                lineTo(815f, 340f)
                lineTo(815f, 460f)
                lineTo(765f, 460f)
                close()
            }
        }.build()
        return _NotificationAudio!!
    }

@Suppress("ObjectPropertyName")
private var _NotificationAudio: ImageVector? = null
