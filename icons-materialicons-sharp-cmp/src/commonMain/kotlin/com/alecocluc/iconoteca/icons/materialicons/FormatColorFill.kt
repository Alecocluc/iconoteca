package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.FormatColorFill: ImageVector
    get() {
        if (_FormatColorFill != null) {
            return _FormatColorFill!!
        }
        _FormatColorFill = ImageVector.Builder(
            name = "FormatColorFill",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 17.62f)
                lineTo(17.62f, 10f)
                lineToRelative(-10f, -10f)
                lineToRelative(-1.41f, 1.41f)
                lineToRelative(2.38f, 2.38f)
                lineTo(2.38f, 10f)
                lineTo(10f, 17.62f)
                close()
                moveToRelative(0f, -12.41f)
                lineTo(14.79f, 10f)
                horizontalLineTo(5.21f)
                lineTo(10f, 5.21f)
                close()
                moveTo(19f, 17f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                curveToRelative(0f, -1.33f, -2f, -3.5f, -2f, -3.5f)
                reflectiveCurveToRelative(-2f, 2.17f, -2f, 3.5f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                close()
                moveTo(2f, 20f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(4f)
                horizontalLineTo(2f)
                close()
            }
        }.build()
        return _FormatColorFill!!
    }

@Suppress("ObjectPropertyName")
private var _FormatColorFill: ImageVector? = null
