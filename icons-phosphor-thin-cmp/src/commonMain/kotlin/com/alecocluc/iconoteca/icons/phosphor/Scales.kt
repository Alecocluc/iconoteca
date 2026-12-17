package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Scales: ImageVector
    get() {
        if (_Scales != null) {
            return _Scales!!
        }
        _Scales = ImageVector.Builder(
            name = "Scales",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.71f, 134.51f)
                lineToRelative(-32f, -80f)
                horizontalLineToRelative(0f)
                arcToRelative(4f, 4f, 0f, false, false, -4.57f, -2.41f)
                lineTo(132f, 67f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(68.79f)
                lineTo(55.13f, 84.1f)
                arcToRelative(4f, 4f, 0f, false, false, -2.84f, 2.41f)
                horizontalLineToRelative(0f)
                verticalLineToRelative(0f)
                horizontalLineToRelative(0f)
                lineToRelative(-32f, 80f)
                arcTo(4f, 4f, 0f, false, false, 20f, 168f)
                curveToRelative(0f, 20.4f, 22.08f, 28f, 36f, 28f)
                reflectiveCurveToRelative(36f, -7.6f, 36f, -28f)
                arcToRelative(4f, 4f, 0f, false, false, -0.29f, -1.49f)
                lineTo(61.46f, 90.88f)
                lineTo(124f, 77f)
                verticalLineTo(212f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(132f)
                verticalLineTo(75.21f)
                lineToRelative(61.47f, -13.66f)
                lineToRelative(-29.18f, 73f)
                arcTo(4f, 4f, 0f, false, false, 164f, 136f)
                curveToRelative(0f, 20.4f, 22.08f, 28f, 36f, 28f)
                reflectiveCurveToRelative(36f, -7.6f, 36f, -28f)
                arcTo(4f, 4f, 0f, false, false, 235.71f, 134.51f)
                close()
                moveTo(56f, 188f)
                curveToRelative(-7.15f, 0f, -27.37f, -3.56f, -28f, -19.27f)
                lineToRelative(28f, -70f)
                lineToRelative(28f, 70f)
                curveTo(83.37f, 184.44f, 63.15f, 188f, 56f, 188f)
                close()
                moveToRelative(144f, -32f)
                curveToRelative(-7.15f, 0f, -27.37f, -3.56f, -28f, -19.27f)
                lineToRelative(28f, -70f)
                lineToRelative(28f, 70f)
                curveTo(227.37f, 152.44f, 207.15f, 156f, 200f, 156f)
                close()
            }
        }.build()
        return _Scales!!
    }

@Suppress("ObjectPropertyName")
private var _Scales: ImageVector? = null
