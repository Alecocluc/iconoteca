package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SignalCellular0Bar: ImageVector
    get() {
        if (_SignalCellular0Bar != null) {
            return _SignalCellular0Bar!!
        }
        _SignalCellular0Bar = ImageVector.Builder(
            name = "SignalCellular0Bar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 22f)
                horizontalLineToRelative(20f)
                verticalLineTo(2f)
                lineTo(2f, 22f)
                close()
                moveToRelative(18f, -2f)
                horizontalLineTo(6.83f)
                lineTo(20f, 6.83f)
                verticalLineTo(20f)
                close()
            }
        }.build()
        return _SignalCellular0Bar!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellular0Bar: ImageVector? = null
