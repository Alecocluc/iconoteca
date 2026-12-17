package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Gamepad: ImageVector
    get() {
        if (_Gamepad != null) {
            return _Gamepad!!
        }
        _Gamepad = ImageVector.Builder(
            name = "Gamepad",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 409f)
                lineTo(369f, 297f)
                lineTo(369f, 80f)
                lineTo(592f, 80f)
                lineTo(592f, 297f)
                lineTo(480f, 409f)
                close()
                moveTo(663f, 591f)
                lineTo(551f, 480f)
                lineTo(663f, 368f)
                lineTo(880f, 368f)
                lineTo(880f, 591f)
                lineTo(663f, 591f)
                close()
                moveTo(80f, 591f)
                lineTo(80f, 368f)
                lineTo(297f, 368f)
                lineTo(409f, 480f)
                lineTo(297f, 591f)
                lineTo(80f, 591f)
                close()
                moveTo(369f, 880f)
                lineTo(369f, 663f)
                lineTo(480f, 551f)
                lineTo(592f, 663f)
                lineTo(592f, 880f)
                lineTo(369f, 880f)
                close()
            }
        }.build()
        return _Gamepad!!
    }

@Suppress("ObjectPropertyName")
private var _Gamepad: ImageVector? = null
