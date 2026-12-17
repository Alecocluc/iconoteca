package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.LegendToggle: ImageVector
    get() {
        if (_LegendToggle != null) {
            return _LegendToggle!!
        }
        _LegendToggle = ImageVector.Builder(
            name = "LegendToggle",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 15f)
                horizontalLineTo(4f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(0f, 2f)
                horizontalLineTo(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(-5f, -6f)
                lineToRelative(5f, -3.55f)
                verticalLineTo(5f)
                lineToRelative(-5f, 3.55f)
                lineTo(10f, 5f)
                lineTo(4f, 8.66f)
                verticalLineTo(11f)
                lineToRelative(5.92f, -3.61f)
                lineTo(15f, 11f)
                close()
            }
        }.build()
        return _LegendToggle!!
    }

@Suppress("ObjectPropertyName")
private var _LegendToggle: ImageVector? = null
