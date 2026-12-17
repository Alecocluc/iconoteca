package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NotificationMultiple: ImageVector
    get() {
        if (_NotificationMultiple != null) {
            return _NotificationMultiple!!
        }
        _NotificationMultiple = ImageVector.Builder(
            name = "NotificationMultiple",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(110f, 880f)
                quadTo(86f, 880f, 68f, 862f)
                quadTo(50f, 844f, 50f, 820f)
                lineTo(50f, 286f)
                lineTo(110f, 286f)
                lineTo(110f, 820f)
                lineTo(675f, 820f)
                lineTo(675f, 880f)
                lineTo(110f, 880f)
                close()
                moveTo(540f, 570f)
                lineTo(230f, 362f)
                lineTo(230f, 700f)
                lineTo(850f, 700f)
                lineTo(850f, 362f)
                lineTo(540f, 570f)
                close()
                moveTo(230f, 760f)
                quadTo(206f, 760f, 188f, 742f)
                quadTo(170f, 724f, 170f, 700f)
                lineTo(170f, 308f)
                quadTo(170f, 288.78f, 180f, 271.39f)
                quadTo(190f, 254f, 204f, 245f)
                lineTo(540f, 39f)
                lineTo(604f, 72f)
                lineTo(239f, 299f)
                lineTo(540f, 498f)
                lineTo(840f, 300f)
                quadTo(851.41f, 292f, 863.21f, 292.5f)
                quadTo(875f, 293f, 886f, 298f)
                quadTo(897f, 303f, 903.5f, 313f)
                quadTo(910f, 323f, 910f, 337f)
                lineTo(910f, 700f)
                quadTo(910f, 724f, 892f, 742f)
                quadTo(874f, 760f, 850f, 760f)
                lineTo(230f, 760f)
                close()
                moveTo(532f, 405f)
                lineTo(416f, 289f)
                lineTo(459f, 246f)
                lineTo(532f, 319f)
                lineTo(716f, 135f)
                lineTo(759f, 178f)
                lineTo(532f, 405f)
                close()
                moveTo(540f, 700f)
                lineTo(850f, 700f)
                lineTo(230f, 700f)
                lineTo(540f, 700f)
                close()
            }
        }.build()
        return _NotificationMultiple!!
    }

@Suppress("ObjectPropertyName")
private var _NotificationMultiple: ImageVector? = null
