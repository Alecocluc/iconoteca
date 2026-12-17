package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.HourglassTop: ImageVector
    get() {
        if (_HourglassTop != null) {
            return _HourglassTop!!
        }
        _HourglassTop = ImageVector.Builder(
            name = "HourglassTop",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(6f, 2f)
                lineToRelative(0.01f, 6f)
                lineTo(10f, 12f)
                lineToRelative(-3.99f, 4.01f)
                lineTo(6f, 22f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-6f)
                lineToRelative(-4f, -4f)
                lineToRelative(4f, -3.99f)
                verticalLineTo(2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(10f, 14.5f)
                verticalLineTo(20f)
                horizontalLineTo(8f)
                verticalLineToRelative(-3.5f)
                lineToRelative(4f, -4f)
                lineToRelative(4f, 4f)
                close()
            }
        }.build()
        return _HourglassTop!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassTop: ImageVector? = null
