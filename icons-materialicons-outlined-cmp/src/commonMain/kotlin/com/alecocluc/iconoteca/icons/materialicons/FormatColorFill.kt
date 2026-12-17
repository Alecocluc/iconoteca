package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.FormatColorFill: ImageVector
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
                moveTo(16.56f, 8.94f)
                lineTo(7.62f, 0f)
                lineTo(6.21f, 1.41f)
                lineToRelative(2.38f, 2.38f)
                lineToRelative(-5.15f, 5.15f)
                arcToRelative(1.49f, 1.49f, 0f, false, false, 0f, 2.12f)
                lineToRelative(5.5f, 5.5f)
                curveToRelative(0.29f, 0.29f, 0.68f, 0.44f, 1.06f, 0.44f)
                reflectiveCurveToRelative(0.77f, -0.15f, 1.06f, -0.44f)
                lineToRelative(5.5f, -5.5f)
                curveToRelative(0.59f, -0.58f, 0.59f, -1.53f, 0f, -2.12f)
                close()
                moveTo(5.21f, 10f)
                lineTo(10f, 5.21f)
                lineTo(14.79f, 10f)
                horizontalLineTo(5.21f)
                close()
                moveTo(19f, 11.5f)
                reflectiveCurveToRelative(-2f, 2.17f, -2f, 3.5f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                curveToRelative(0f, -1.33f, -2f, -3.5f, -2f, -3.5f)
                close()
                moveTo(2f, 20f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(4f)
                horizontalLineTo(2f)
                verticalLineToRelative(-4f)
                close()
            }
        }.build()
        return _FormatColorFill!!
    }

@Suppress("ObjectPropertyName")
private var _FormatColorFill: ImageVector? = null
