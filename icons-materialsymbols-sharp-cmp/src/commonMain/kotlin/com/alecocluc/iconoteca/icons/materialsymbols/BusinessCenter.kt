package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.BusinessCenter: ImageVector
    get() {
        if (_BusinessCenter != null) {
            return _BusinessCenter!!
        }
        _BusinessCenter = ImageVector.Builder(
            name = "BusinessCenter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 840f)
                lineTo(80f, 240f)
                lineTo(320f, 240f)
                lineTo(320f, 80f)
                lineTo(640f, 80f)
                lineTo(640f, 240f)
                lineTo(880f, 240f)
                lineTo(880f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(380f, 240f)
                lineTo(580f, 240f)
                lineTo(580f, 140f)
                lineTo(380f, 140f)
                lineTo(380f, 240f)
                close()
                moveTo(820f, 589f)
                lineTo(571f, 589f)
                lineTo(571f, 649f)
                lineTo(391f, 649f)
                lineTo(391f, 589f)
                lineTo(140f, 589f)
                lineTo(140f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 589f)
                close()
                moveTo(451f, 589f)
                lineTo(511f, 589f)
                lineTo(511f, 529f)
                lineTo(451f, 529f)
                lineTo(451f, 589f)
                close()
                moveTo(140f, 529f)
                lineTo(391f, 529f)
                lineTo(391f, 469f)
                lineTo(571f, 469f)
                lineTo(571f, 529f)
                lineTo(820f, 529f)
                lineTo(820f, 300f)
                lineTo(140f, 300f)
                lineTo(140f, 529f)
                close()
                moveTo(480f, 559f)
                close()
            }
        }.build()
        return _BusinessCenter!!
    }

@Suppress("ObjectPropertyName")
private var _BusinessCenter: ImageVector? = null
