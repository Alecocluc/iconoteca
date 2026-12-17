package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.UserAttributes: ImageVector
    get() {
        if (_UserAttributes != null) {
            return _UserAttributes!!
        }
        _UserAttributes = ImageVector.Builder(
            name = "UserAttributes",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(532f, 260f)
                lineTo(532f, 200f)
                lineTo(880f, 200f)
                lineTo(880f, 260f)
                lineTo(532f, 260f)
                close()
                moveTo(532f, 420f)
                lineTo(532f, 360f)
                lineTo(880f, 360f)
                lineTo(880f, 420f)
                lineTo(532f, 420f)
                close()
                moveTo(532f, 580f)
                lineTo(532f, 520f)
                lineTo(880f, 520f)
                lineTo(880f, 580f)
                lineTo(532f, 580f)
                close()
                moveTo(235.5f, 523.5f)
                quadTo(202f, 490f, 202f, 439f)
                quadTo(202f, 388f, 235.5f, 354.5f)
                quadTo(269f, 321f, 320f, 321f)
                quadTo(371f, 321f, 404.5f, 354.5f)
                quadTo(438f, 388f, 438f, 439f)
                quadTo(438f, 490f, 404.5f, 523.5f)
                quadTo(371f, 557f, 320f, 557f)
                quadTo(269f, 557f, 235.5f, 523.5f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 734f)
                quadTo(80f, 715f, 89f, 698f)
                quadTo(98f, 681f, 113f, 674f)
                quadTo(158f, 642f, 211.5f, 626.5f)
                quadTo(265f, 611f, 320f, 611f)
                quadTo(375f, 611f, 428f, 628f)
                quadTo(481f, 645f, 527f, 674f)
                quadTo(541f, 684f, 550.5f, 699.5f)
                quadTo(560f, 715f, 560f, 734f)
                lineTo(560f, 800f)
                lineTo(80f, 800f)
                close()
            }
        }.build()
        return _UserAttributes!!
    }

@Suppress("ObjectPropertyName")
private var _UserAttributes: ImageVector? = null
