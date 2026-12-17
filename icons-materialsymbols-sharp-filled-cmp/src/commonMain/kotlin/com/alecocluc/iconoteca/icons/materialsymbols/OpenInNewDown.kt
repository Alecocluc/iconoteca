package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.OpenInNewDown: ImageVector
    get() {
        if (_OpenInNewDown != null) {
            return _OpenInNewDown!!
        }
        _OpenInNewDown = ImageVector.Builder(
            name = "OpenInNewDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 520f)
                lineTo(780f, 520f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(520f, 780f)
                lineTo(520f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(580f, 840f)
                lineTo(580f, 780f)
                lineTo(738f, 780f)
                lineTo(356f, 398f)
                lineTo(398f, 356f)
                lineTo(780f, 737f)
                lineTo(780f, 580f)
                lineTo(840f, 580f)
                lineTo(840f, 840f)
                lineTo(580f, 840f)
                close()
            }
        }.build()
        return _OpenInNewDown!!
    }

@Suppress("ObjectPropertyName")
private var _OpenInNewDown: ImageVector? = null
