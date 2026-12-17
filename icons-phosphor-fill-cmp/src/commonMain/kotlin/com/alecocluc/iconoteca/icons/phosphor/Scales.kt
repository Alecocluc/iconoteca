package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Scales: ImageVector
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
                moveTo(239.43f, 133f)
                lineToRelative(-32f, -80f)
                arcTo(8f, 8f, 0f, false, false, 200f, 48f)
                arcToRelative(8.27f, 8.27f, 0f, false, false, -1.73f, 0.21f)
                lineTo(136f, 62f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(65.58f)
                lineTo(54.27f, 80.21f)
                arcTo(8f, 8f, 0f, false, false, 48.57f, 85f)
                lineToRelative(-32f, 80f)
                arcToRelative(7.92f, 7.92f, 0f, false, false, -0.57f, 3f)
                curveToRelative(0f, 23.31f, 24.54f, 32f, 40f, 32f)
                reflectiveCurveToRelative(40f, -8.69f, 40f, -32f)
                arcToRelative(7.92f, 7.92f, 0f, false, false, -0.57f, -3f)
                lineTo(66.92f, 93.77f)
                lineTo(120f, 82f)
                verticalLineTo(208f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(136f)
                verticalLineTo(78.42f)
                lineTo(187f, 67.1f)
                lineTo(160.57f, 133f)
                arcToRelative(7.92f, 7.92f, 0f, false, false, -0.57f, 3f)
                curveToRelative(0f, 23.31f, 24.54f, 32f, 40f, 32f)
                reflectiveCurveToRelative(40f, -8.69f, 40f, -32f)
                arcTo(7.92f, 7.92f, 0f, false, false, 239.43f, 133f)
                close()
                moveToRelative(-160f, 35f)
                horizontalLineTo(32.62f)
                lineTo(56f, 109.54f)
                close()
                moveToRelative(97.24f, -32f)
                lineTo(200f, 77.54f)
                lineTo(223.38f, 136f)
                close()
            }
        }.build()
        return _Scales!!
    }

@Suppress("ObjectPropertyName")
private var _Scales: ImageVector? = null
