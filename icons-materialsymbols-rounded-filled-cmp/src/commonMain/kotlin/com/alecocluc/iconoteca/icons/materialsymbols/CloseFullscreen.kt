package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CloseFullscreen: ImageVector
    get() {
        if (_CloseFullscreen != null) {
            return _CloseFullscreen!!
        }
        _CloseFullscreen = ImageVector.Builder(
            name = "CloseFullscreen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(420f, 582f)
                lineTo(143f, 859f)
                quadTo(134f, 868f, 122f, 868f)
                quadTo(110f, 868f, 101f, 859f)
                quadTo(92f, 850f, 92f, 838f)
                quadTo(92f, 826f, 101f, 817f)
                lineTo(378f, 540f)
                lineTo(190f, 540f)
                quadTo(177f, 540f, 168.5f, 531.5f)
                quadTo(160f, 523f, 160f, 510f)
                quadTo(160f, 497f, 168.5f, 488.5f)
                quadTo(177f, 480f, 190f, 480f)
                lineTo(450f, 480f)
                quadTo(463f, 480f, 471.5f, 488.5f)
                quadTo(480f, 497f, 480f, 510f)
                lineTo(480f, 770f)
                quadTo(480f, 783f, 471.5f, 791.5f)
                quadTo(463f, 800f, 450f, 800f)
                quadTo(437f, 800f, 428.5f, 791.5f)
                quadTo(420f, 783f, 420f, 770f)
                lineTo(420f, 582f)
                close()
                moveTo(582f, 420f)
                lineTo(770f, 420f)
                quadTo(783f, 420f, 791.5f, 428.5f)
                quadTo(800f, 437f, 800f, 450f)
                quadTo(800f, 463f, 791.5f, 471.5f)
                quadTo(783f, 480f, 770f, 480f)
                lineTo(510f, 480f)
                quadTo(497f, 480f, 488.5f, 471.5f)
                quadTo(480f, 463f, 480f, 450f)
                lineTo(480f, 190f)
                quadTo(480f, 177f, 488.5f, 168.5f)
                quadTo(497f, 160f, 510f, 160f)
                quadTo(523f, 160f, 531.5f, 168.5f)
                quadTo(540f, 177f, 540f, 190f)
                lineTo(540f, 378f)
                lineTo(817f, 101f)
                quadTo(826f, 92f, 838f, 92f)
                quadTo(850f, 92f, 859f, 101f)
                quadTo(868f, 110f, 868f, 122f)
                quadTo(868f, 134f, 859f, 143f)
                lineTo(582f, 420f)
                close()
            }
        }.build()
        return _CloseFullscreen!!
    }

@Suppress("ObjectPropertyName")
private var _CloseFullscreen: ImageVector? = null
