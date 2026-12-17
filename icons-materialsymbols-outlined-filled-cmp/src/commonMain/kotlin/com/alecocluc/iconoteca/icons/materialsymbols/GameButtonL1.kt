package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.GameButtonL1: ImageVector
    get() {
        if (_GameButtonL1 != null) {
            return _GameButtonL1!!
        }
        _GameButtonL1 = ImageVector.Builder(
            name = "GameButtonL1",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(585f, 621f)
                lineTo(633f, 621f)
                lineTo(633f, 339f)
                lineTo(593f, 339f)
                lineTo(502f, 411f)
                lineTo(527f, 444f)
                lineTo(585f, 397f)
                lineTo(585f, 621f)
                close()
                moveTo(328f, 621f)
                lineTo(501f, 621f)
                lineTo(501f, 575f)
                lineTo(378f, 575f)
                lineTo(378f, 340f)
                lineTo(328f, 340f)
                lineTo(328f, 621f)
                close()
                moveTo(880f, 160f)
                lineTo(880f, 646f)
                quadTo(880f, 710f, 835.5f, 755f)
                quadTo(791f, 800f, 727f, 800f)
                lineTo(233f, 800f)
                quadTo(169f, 800f, 124.5f, 755f)
                quadTo(80f, 710f, 80f, 646f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                close()
            }
        }.build()
        return _GameButtonL1!!
    }

@Suppress("ObjectPropertyName")
private var _GameButtonL1: ImageVector? = null
