package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MonitorHeart: ImageVector
    get() {
        if (_MonitorHeart != null) {
            return _MonitorHeart!!
        }
        _MonitorHeart = ImageVector.Builder(
            name = "MonitorHeart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 390f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 390f)
                lineTo(820f, 390f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 390f)
                lineTo(80f, 390f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 570f)
                lineTo(140f, 570f)
                lineTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 570f)
                lineTo(880f, 570f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(301f, 510f)
                lineTo(380f, 668f)
                lineTo(420f, 668f)
                lineTo(560f, 388f)
                lineTo(621f, 510f)
                lineTo(880f, 510f)
                lineTo(880f, 450f)
                lineTo(659f, 450f)
                lineTo(580f, 293f)
                lineTo(540f, 293f)
                lineTo(400f, 572f)
                lineTo(339f, 450f)
                lineTo(80f, 450f)
                lineTo(80f, 510f)
                lineTo(301f, 510f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _MonitorHeart!!
    }

@Suppress("ObjectPropertyName")
private var _MonitorHeart: ImageVector? = null
