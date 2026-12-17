package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.AutoFixHigh: ImageVector
    get() {
        if (_AutoFixHigh != null) {
            return _AutoFixHigh!!
        }
        _AutoFixHigh = ImageVector.Builder(
            name = "AutoFixHigh",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20f, 7f)
                lineToRelative(0.94f, -2.06f)
                lineTo(23f, 4f)
                lineToRelative(-2.06f, -0.94f)
                lineTo(20f, 1f)
                lineToRelative(-0.94f, 2.06f)
                lineTo(17f, 4f)
                lineToRelative(2.06f, 0.94f)
                close()
                moveTo(8.5f, 7f)
                lineToRelative(0.94f, -2.06f)
                lineTo(11.5f, 4f)
                lineToRelative(-2.06f, -0.94f)
                lineTo(8.5f, 1f)
                lineToRelative(-0.94f, 2.06f)
                lineTo(5.5f, 4f)
                lineToRelative(2.06f, 0.94f)
                close()
                moveTo(20f, 12.5f)
                lineToRelative(-0.94f, 2.06f)
                lineToRelative(-2.06f, 0.94f)
                lineToRelative(2.06f, 0.94f)
                lineToRelative(0.94f, 2.06f)
                lineToRelative(0.94f, -2.06f)
                lineTo(23f, 15.5f)
                lineToRelative(-2.06f, -0.94f)
                close()
                moveToRelative(-1.59f, -2.67f)
                lineToRelative(-4.24f, -4.24f)
                lineTo(1.59f, 18.17f)
                lineToRelative(4.24f, 4.24f)
                lineTo(18.41f, 9.83f)
                close()
                moveToRelative(-4.2f, 1.38f)
                lineTo(12.8f, 9.8f)
                lineToRelative(1.38f, -1.38f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(-1.38f, 1.38f)
                close()
            }
        }.build()
        return _AutoFixHigh!!
    }

@Suppress("ObjectPropertyName")
private var _AutoFixHigh: ImageVector? = null
