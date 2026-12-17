package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.NotificationMultiple: ImageVector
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
                moveTo(50f, 880f)
                lineTo(50f, 286f)
                lineTo(110f, 286f)
                lineTo(110f, 820f)
                lineTo(675f, 820f)
                lineTo(675f, 880f)
                lineTo(50f, 880f)
                close()
                moveTo(540f, 570f)
                lineTo(230f, 362f)
                lineTo(230f, 700f)
                lineTo(850f, 700f)
                lineTo(850f, 362f)
                lineTo(540f, 570f)
                close()
                moveTo(170f, 760f)
                lineTo(170f, 266f)
                lineTo(540f, 39f)
                lineTo(604f, 72f)
                lineTo(239f, 299f)
                lineTo(540f, 498f)
                lineTo(863f, 285f)
                lineTo(910f, 308f)
                lineTo(910f, 760f)
                lineTo(170f, 760f)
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
