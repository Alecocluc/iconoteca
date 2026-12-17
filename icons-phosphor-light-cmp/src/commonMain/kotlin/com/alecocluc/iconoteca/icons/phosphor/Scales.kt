package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Scales: ImageVector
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
                moveTo(237.57f, 133.77f)
                lineToRelative(-32f, -80f)
                horizontalLineToRelative(0f)
                arcToRelative(6f, 6f, 0f, false, false, -6.86f, -3.63f)
                lineTo(134f, 64.52f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(67.19f)
                lineToRelative(-67.3f, 15f)
                arcToRelative(6f, 6f, 0f, false, false, -4.27f, 3.63f)
                horizontalLineToRelative(0f)
                verticalLineToRelative(0f)
                lineToRelative(-32f, 80f)
                arcTo(6.1f, 6.1f, 0f, false, false, 18f, 168f)
                curveToRelative(0f, 21.86f, 23.31f, 30f, 38f, 30f)
                reflectiveCurveToRelative(38f, -8.14f, 38f, -30f)
                arcToRelative(6.1f, 6.1f, 0f, false, false, -0.43f, -2.23f)
                lineTo(64.19f, 92.33f)
                lineTo(122f, 79.48f)
                verticalLineTo(210f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(134f)
                verticalLineTo(76.81f)
                lineToRelative(56.21f, -12.49f)
                lineToRelative(-27.78f, 69.45f)
                arcTo(6.1f, 6.1f, 0f, false, false, 162f, 136f)
                curveToRelative(0f, 21.86f, 23.31f, 30f, 38f, 30f)
                reflectiveCurveToRelative(38f, -8.14f, 38f, -30f)
                arcTo(6.1f, 6.1f, 0f, false, false, 237.57f, 133.77f)
                close()
                moveTo(56f, 186f)
                arcToRelative(36.89f, 36.89f, 0f, false, true, -17.48f, -4.56f)
                curveToRelative(-5.37f, -3.13f, -8.15f, -7.18f, -8.49f, -12.37f)
                lineToRelative(26f, -64.91f)
                lineToRelative(26f, 64.91f)
                curveTo(81.06f, 182.85f, 62.58f, 186f, 56f, 186f)
                close()
                moveToRelative(144f, -32f)
                arcToRelative(36.89f, 36.89f, 0f, false, true, -17.48f, -4.56f)
                curveToRelative(-5.37f, -3.13f, -8.15f, -7.18f, -8.49f, -12.37f)
                lineToRelative(26f, -64.91f)
                lineToRelative(26f, 64.91f)
                curveTo(225.06f, 150.85f, 206.58f, 154f, 200f, 154f)
                close()
            }
        }.build()
        return _Scales!!
    }

@Suppress("ObjectPropertyName")
private var _Scales: ImageVector? = null
