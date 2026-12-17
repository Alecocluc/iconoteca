package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.EventBusy: ImageVector
    get() {
        if (_EventBusy != null) {
            return _EventBusy!!
        }
        _EventBusy = ImageVector.Builder(
            name = "EventBusy",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(381f, 742f)
                lineTo(338f, 699f)
                lineTo(438f, 600f)
                lineTo(338f, 501f)
                lineTo(381f, 458f)
                lineTo(480f, 558f)
                lineTo(579f, 458f)
                lineTo(622f, 501f)
                lineTo(522f, 600f)
                lineTo(622f, 699f)
                lineTo(579f, 742f)
                lineTo(480f, 642f)
                lineTo(381f, 742f)
                close()
                moveTo(120f, 880f)
                lineTo(120f, 140f)
                lineTo(245f, 140f)
                lineTo(245f, 80f)
                lineTo(310f, 80f)
                lineTo(310f, 140f)
                lineTo(650f, 140f)
                lineTo(650f, 80f)
                lineTo(715f, 80f)
                lineTo(715f, 140f)
                lineTo(840f, 140f)
                lineTo(840f, 880f)
                lineTo(120f, 880f)
                close()
                moveTo(180f, 820f)
                lineTo(780f, 820f)
                lineTo(780f, 390f)
                lineTo(180f, 390f)
                lineTo(180f, 820f)
                close()
                moveTo(180f, 330f)
                lineTo(780f, 330f)
                lineTo(780f, 200f)
                lineTo(180f, 200f)
                lineTo(180f, 330f)
                close()
                moveTo(180f, 330f)
                lineTo(180f, 200f)
                lineTo(180f, 330f)
                close()
            }
        }.build()
        return _EventBusy!!
    }

@Suppress("ObjectPropertyName")
private var _EventBusy: ImageVector? = null
