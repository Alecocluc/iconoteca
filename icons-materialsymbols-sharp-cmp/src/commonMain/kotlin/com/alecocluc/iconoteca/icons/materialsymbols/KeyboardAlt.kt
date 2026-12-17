package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.KeyboardAlt: ImageVector
    get() {
        if (_KeyboardAlt != null) {
            return _KeyboardAlt!!
        }
        _KeyboardAlt = ImageVector.Builder(
            name = "KeyboardAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 800f)
                lineTo(40f, 160f)
                lineTo(920f, 160f)
                lineTo(920f, 800f)
                lineTo(40f, 800f)
                close()
                moveTo(100f, 740f)
                lineTo(860f, 740f)
                lineTo(860f, 220f)
                lineTo(100f, 220f)
                lineTo(100f, 740f)
                close()
                moveTo(327f, 676f)
                lineTo(633f, 676f)
                lineTo(633f, 616f)
                lineTo(327f, 616f)
                lineTo(327f, 676f)
                close()
                moveTo(204f, 531f)
                lineTo(264f, 531f)
                lineTo(264f, 471f)
                lineTo(204f, 471f)
                lineTo(204f, 531f)
                close()
                moveTo(368f, 531f)
                lineTo(428f, 531f)
                lineTo(428f, 471f)
                lineTo(368f, 471f)
                lineTo(368f, 531f)
                close()
                moveTo(532f, 531f)
                lineTo(592f, 531f)
                lineTo(592f, 471f)
                lineTo(532f, 471f)
                lineTo(532f, 531f)
                close()
                moveTo(696f, 531f)
                lineTo(756f, 531f)
                lineTo(756f, 471f)
                lineTo(696f, 471f)
                lineTo(696f, 531f)
                close()
                moveTo(204f, 386f)
                lineTo(264f, 386f)
                lineTo(264f, 326f)
                lineTo(204f, 326f)
                lineTo(204f, 386f)
                close()
                moveTo(368f, 386f)
                lineTo(428f, 386f)
                lineTo(428f, 326f)
                lineTo(368f, 326f)
                lineTo(368f, 386f)
                close()
                moveTo(532f, 386f)
                lineTo(592f, 386f)
                lineTo(592f, 326f)
                lineTo(532f, 326f)
                lineTo(532f, 386f)
                close()
                moveTo(696f, 386f)
                lineTo(756f, 386f)
                lineTo(756f, 326f)
                lineTo(696f, 326f)
                lineTo(696f, 386f)
                close()
                moveTo(100f, 740f)
                lineTo(100f, 220f)
                lineTo(100f, 740f)
                close()
            }
        }.build()
        return _KeyboardAlt!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardAlt: ImageVector? = null
