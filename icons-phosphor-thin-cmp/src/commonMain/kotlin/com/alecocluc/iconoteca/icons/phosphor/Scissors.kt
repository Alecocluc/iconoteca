package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Scissors: ImageVector
    get() {
        if (_Scissors != null) {
            return _Scissors!!
        }
        _Scissors = ImageVector.Builder(
            name = "Scissors",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(161f, 110.87f)
                arcToRelative(4f, 4f, 0f, false, true, 1.05f, -5.56f)
                lineTo(229.74f, 59f)
                arcToRelative(4f, 4f, 0f, false, true, 4.52f, 6.61f)
                lineToRelative(-67.67f, 46.3f)
                arcToRelative(4f, 4f, 0f, false, true, -5.56f, -1f)
                close()
                moveTo(235.3f, 196f)
                arcToRelative(4f, 4f, 0f, false, true, -5.56f, 1f)
                lineTo(136f, 132.85f)
                lineTo(88.47f, 165.38f)
                arcToRelative(32f, 32f, 0f, true, true, -5.84f, -8f)
                curveToRelative(0.45f, 0.45f, 0.89f, 0.92f, 1.31f, 1.4f)
                lineToRelative(45f, -30.78f)
                lineToRelative(-45f, -30.78f)
                curveToRelative(-0.42f, 0.48f, -0.86f, 1f, -1.31f, 1.4f)
                arcToRelative(31.86f, 31.86f, 0f, true, true, 5.84f, -8f)
                lineToRelative(49.69f, 34f)
                horizontalLineToRelative(0f)
                lineToRelative(96.09f, 65.76f)
                arcTo(4f, 4f, 0f, false, true, 235.3f, 196f)
                close()
                moveTo(77f, 93f)
                arcToRelative(24.42f, 24.42f, 0f, false, false, 2.82f, -3.38f)
                reflectiveCurveToRelative(0f, 0f, 0f, 0f)
                lineToRelative(0f, 0f)
                arcTo(24f, 24f, 0f, true, false, 77f, 93f)
                close()
                moveTo(84f, 180f)
                arcToRelative(23.75f, 23.75f, 0f, false, false, -4.15f, -13.49f)
                lineToRelative(0f, -0.06f)
                lineToRelative(0f, 0f)
                arcTo(24.5f, 24.5f, 0f, false, false, 77f, 163f)
                arcTo(24f, 24f, 0f, true, false, 77f, 197f)
                horizontalLineToRelative(0f)
                arcTo(23.85f, 23.85f, 0f, false, false, 84f, 180f)
                close()
            }
        }.build()
        return _Scissors!!
    }

@Suppress("ObjectPropertyName")
private var _Scissors: ImageVector? = null
