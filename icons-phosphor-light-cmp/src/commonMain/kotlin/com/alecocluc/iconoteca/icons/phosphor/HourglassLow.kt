package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.HourglassLow: ImageVector
    get() {
        if (_HourglassLow != null) {
            return _HourglassLow!!
        }
        _HourglassLow = ImageVector.Builder(
            name = "HourglassLow",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(198f, 75.64f)
                verticalLineTo(40f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(72f)
                arcTo(14f, 14f, 0f, false, false, 58f, 40f)
                verticalLineTo(76f)
                arcToRelative(14.06f, 14.06f, 0f, false, false, 5.6f, 11.2f)
                lineTo(118f, 128f)
                lineTo(63.6f, 168.8f)
                arcTo(14.06f, 14.06f, 0f, false, false, 58f, 180f)
                verticalLineToRelative(36f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(184f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(180.36f)
                arcToRelative(14.08f, 14.08f, 0f, false, false, -5.56f, -11.17f)
                lineTo(138f, 128f)
                lineToRelative(54.49f, -41.19f)
                arcTo(14.08f, 14.08f, 0f, false, false, 198f, 75.64f)
                close()
                moveTo(184.2f, 178f)
                horizontalLineTo(71.33f)
                lineTo(128f, 135.51f)
                close()
                moveToRelative(-0.2f, 40f)
                horizontalLineTo(72f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(190f)
                horizontalLineTo(186f)
                verticalLineToRelative(26f)
                arcTo(2f, 2f, 0f, false, true, 184f, 218f)
                close()
                moveToRelative(2f, -142.36f)
                arcToRelative(2f, 2f, 0f, false, true, -0.79f, 1.6f)
                lineTo(128f, 120.49f)
                lineTo(70.8f, 77.6f)
                arcTo(2f, 2f, 0f, false, true, 70f, 76f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(184f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _HourglassLow!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassLow: ImageVector? = null
