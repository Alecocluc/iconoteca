package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.FileCsv: ImageVector
    get() {
        if (_FileCsv != null) {
            return _FileCsv!!
        }
        _FileCsv = ImageVector.Builder(
            name = "FileCsv",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.65f, 82.34f)
                lineToRelative(-56f, -56f)
                arcTo(8f, 8f, 0f, false, false, 152f, 24f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 213.65f, 82.34f)
                close()
                moveTo(152f, 88f)
                verticalLineTo(44f)
                lineToRelative(44f, 44f)
                close()
                moveTo(48f, 180f)
                curveToRelative(0f, 11f, 7.18f, 20f, 16f, 20f)
                arcToRelative(14.24f, 14.24f, 0f, false, false, 10.22f, -4.66f)
                arcTo(8f, 8f, 0f, false, true, 85.78f, 206.4f)
                arcTo(30.06f, 30.06f, 0f, false, true, 64f, 216f)
                curveToRelative(-17.64f, 0f, -32f, -16.15f, -32f, -36f)
                reflectiveCurveToRelative(14.36f, -36f, 32f, -36f)
                arcToRelative(30.06f, 30.06f, 0f, false, true, 21.78f, 9.6f)
                arcToRelative(8f, 8f, 0f, false, true, -11.56f, 11.06f)
                arcTo(14.17f, 14.17f, 0f, false, false, 64f, 160f)
                curveTo(55.18f, 160f, 48f, 169f, 48f, 180f)
                close()
                moveToRelative(103.81f, 16.31f)
                arcToRelative(20.82f, 20.82f, 0f, false, true, -9.19f, 15.23f)
                curveTo(137.43f, 215f, 131f, 216f, 125.13f, 216f)
                arcToRelative(61.34f, 61.34f, 0f, false, true, -15.19f, -2f)
                arcToRelative(8f, 8f, 0f, false, true, 4.31f, -15.41f)
                curveToRelative(4.38f, 1.2f, 14.95f, 2.7f, 19.55f, -0.36f)
                curveToRelative(0.88f, -0.59f, 1.83f, -1.52f, 2.14f, -3.93f)
                curveToRelative(0.34f, -2.67f, -0.72f, -4.1f, -12.78f, -7.59f)
                curveToRelative(-9.35f, -2.7f, -25f, -7.23f, -23f, -23.11f)
                arcToRelative(20.58f, 20.58f, 0f, false, true, 9f, -14.95f)
                curveToRelative(11.85f, -8f, 30.72f, -3.31f, 32.84f, -2.76f)
                arcToRelative(8f, 8f, 0f, false, true, -4.07f, 15.48f)
                curveToRelative(-4.49f, -1.17f, -15.23f, -2.56f, -19.83f, 0.56f)
                arcToRelative(4.57f, 4.57f, 0f, false, false, -2f, 3.67f)
                curveToRelative(-0.11f, 0.9f, -0.13f, 1.09f, 1.12f, 1.9f)
                curveToRelative(2.31f, 1.49f, 6.45f, 2.68f, 10.45f, 3.84f)
                curveTo(137.49f, 174.17f, 154f, 179f, 151.81f, 196.31f)
                close()
                moveToRelative(63.72f, -41.62f)
                lineToRelative(-20f, 56f)
                arcToRelative(8f, 8f, 0f, false, true, -15.07f, 0f)
                lineToRelative(-20f, -56f)
                arcToRelative(8f, 8f, 0f, false, true, 15.07f, -5.38f)
                lineTo(188f, 184.21f)
                lineToRelative(12.46f, -34.9f)
                arcToRelative(8f, 8f, 0f, false, true, 15.07f, 5.38f)
                close()
            }
        }.build()
        return _FileCsv!!
    }

@Suppress("ObjectPropertyName")
private var _FileCsv: ImageVector? = null
