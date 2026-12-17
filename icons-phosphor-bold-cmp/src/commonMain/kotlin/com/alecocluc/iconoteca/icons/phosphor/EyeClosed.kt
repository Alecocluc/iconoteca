package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.EyeClosed: ImageVector
    get() {
        if (_EyeClosed != null) {
            return _EyeClosed!!
        }
        _EyeClosed = ImageVector.Builder(
            name = "EyeClosed",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(234.42f, 162f)
                arcTo(12f, 12f, 0f, true, true, 213.58f, 174f)
                lineToRelative(-16.86f, -29.5f)
                arcToRelative(127.19f, 127.19f, 0f, false, true, -30.17f, 13.86f)
                lineTo(171.84f, 190f)
                arcToRelative(12f, 12f, 0f, false, true, -9.87f, 13.8f)
                arcToRelative(11.22f, 11.22f, 0f, false, true, -2f, 0.17f)
                arcToRelative(12f, 12f, 0f, false, true, -11.82f, -10f)
                lineTo(143f, 163.17f)
                arcToRelative(136.5f, 136.5f, 0f, false, true, -30.06f, 0f)
                lineTo(107.84f, 194f)
                arcTo(12f, 12f, 0f, false, true, 96f, 204f)
                arcToRelative(11.22f, 11.22f, 0f, false, true, -2f, -0.17f)
                arcTo(12f, 12f, 0f, false, true, 84.16f, 190f)
                lineToRelative(5.29f, -31.72f)
                arcToRelative(127.19f, 127.19f, 0f, false, true, -30.17f, -13.86f)
                lineTo(42.42f, 174f)
                arcTo(12f, 12f, 0f, true, true, 21.58f, 162f)
                lineTo(40f, 129.85f)
                arcToRelative(159.73f, 159.73f, 0f, false, true, -17.31f, -18.31f)
                arcTo(12f, 12f, 0f, false, true, 41.34f, 96.46f)
                curveTo(57.38f, 116.32f, 85.44f, 140f, 128f, 140f)
                reflectiveCurveToRelative(70.62f, -23.68f, 86.66f, -43.54f)
                arcToRelative(12f, 12f, 0f, false, true, 18.67f, 15.08f)
                arcTo(159.73f, 159.73f, 0f, false, true, 216f, 129.85f)
                close()
            }
        }.build()
        return _EyeClosed!!
    }

@Suppress("ObjectPropertyName")
private var _EyeClosed: ImageVector? = null
