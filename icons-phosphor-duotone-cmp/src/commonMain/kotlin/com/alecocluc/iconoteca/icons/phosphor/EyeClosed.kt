package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.EyeClosed: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 104f)
                curveToRelative(-16.81f, 20.81f, -47.63f, 48f, -96f, 48f)
                reflectiveCurveToRelative(-79.19f, -27.19f, -96f, -48f)
                curveToRelative(16.81f, -20.81f, 47.63f, -48f, 96f, -48f)
                reflectiveCurveTo(207.19f, 83.19f, 224f, 104f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 175f)
                arcToRelative(8f, 8f, 0f, false, true, -10.92f, -3f)
                lineToRelative(-19f, -33.2f)
                arcTo(123.23f, 123.23f, 0f, false, true, 162f, 155.46f)
                lineToRelative(5.87f, 35.22f)
                arcToRelative(8f, 8f, 0f, false, true, -6.58f, 9.21f)
                arcTo(8.4f, 8.4f, 0f, false, true, 160f, 200f)
                arcToRelative(8f, 8f, 0f, false, true, -7.88f, -6.69f)
                lineToRelative(-5.77f, -34.58f)
                arcToRelative(133.06f, 133.06f, 0f, false, true, -36.68f, 0f)
                lineToRelative(-5.77f, 34.58f)
                arcTo(8f, 8f, 0f, false, true, 96f, 200f)
                arcToRelative(8.4f, 8.4f, 0f, false, true, -1.32f, -0.11f)
                arcToRelative(8f, 8f, 0f, false, true, -6.58f, -9.21f)
                lineTo(94f, 155.46f)
                arcToRelative(123.23f, 123.23f, 0f, false, true, -36.06f, -16.69f)
                lineTo(39f, 172f)
                arcTo(8f, 8f, 0f, true, true, 25.06f, 164f)
                lineToRelative(20f, -35f)
                arcToRelative(153.47f, 153.47f, 0f, false, true, -19.3f, -20f)
                arcTo(8f, 8f, 0f, true, true, 38.22f, 99f)
                curveToRelative(16.6f, 20.54f, 45.64f, 45f, 89.78f, 45f)
                reflectiveCurveToRelative(73.18f, -24.49f, 89.78f, -45f)
                arcTo(8f, 8f, 0f, true, true, 230.22f, 109f)
                arcToRelative(153.47f, 153.47f, 0f, false, true, -19.3f, 20f)
                lineToRelative(20f, 35f)
                arcTo(8f, 8f, 0f, false, true, 228f, 175f)
                close()
            }
        }.build()
        return _EyeClosed!!
    }

@Suppress("ObjectPropertyName")
private var _EyeClosed: ImageVector? = null
