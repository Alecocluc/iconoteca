package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.HourglassDisabled: ImageVector
    get() {
        if (_HourglassDisabled != null) {
            return _HourglassDisabled!!
        }
        _HourglassDisabled = ImageVector.Builder(
            name = "HourglassDisabled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 4f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(3.5f)
                lineToRelative(-2.84f, 2.84f)
                lineToRelative(1.25f, 1.25f)
                lineTo(18f, 8.01f)
                lineTo(17.99f, 8f)
                horizontalLineTo(18f)
                verticalLineTo(2f)
                horizontalLineTo(6f)
                verticalLineToRelative(1.17f)
                lineToRelative(2f, 2f)
                close()
                moveTo(2.1f, 2.1f)
                lineTo(0.69f, 3.51f)
                lineToRelative(8.9f, 8.9f)
                lineTo(6f, 16f)
                lineToRelative(0.01f, 0.01f)
                horizontalLineTo(6f)
                verticalLineTo(22f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-1.17f)
                lineToRelative(2.49f, 2.49f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.1f, 2.1f)
                close()
                moveTo(16f, 20f)
                horizontalLineTo(8f)
                verticalLineToRelative(-3.5f)
                lineToRelative(2.84f, -2.84f)
                lineTo(16f, 18.83f)
                verticalLineTo(20f)
                close()
            }
        }.build()
        return _HourglassDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassDisabled: ImageVector? = null
