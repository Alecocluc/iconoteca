package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SignalCellular4Bar: ImageVector
    get() {
        if (_SignalCellular4Bar != null) {
            return _SignalCellular4Bar!!
        }
        _SignalCellular4Bar = ImageVector.Builder(
            name = "SignalCellular4Bar",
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
            }
        }.build()
        return _SignalCellular4Bar!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellular4Bar: ImageVector? = null
