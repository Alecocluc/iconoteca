package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowClockwise: ImageVector
    get() {
        if (_ArrowClockwise != null) {
            return _ArrowClockwise!!
        }
        _ArrowClockwise = ImageVector.Builder(
            name = "ArrowClockwise",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 56f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, true, -5.66f, -13.66f)
                lineToRelative(17f, -17f)
                lineToRelative(-10.55f, -9.65f)
                lineToRelative(-0.25f, -0.24f)
                arcToRelative(80f, 80f, 0f, true, false, -1.67f, 114.78f)
                arcToRelative(8f, 8f, 0f, true, true, 11f, 11.63f)
                arcTo(95.44f, 95.44f, 0f, false, true, 128f, 224f)
                horizontalLineToRelative(-1.32f)
                arcTo(96f, 96f, 0f, true, true, 195.75f, 60f)
                lineToRelative(10.93f, 10f)
                lineTo(226.34f, 50.3f)
                arcTo(8f, 8f, 0f, false, true, 240f, 56f)
                close()
            }
        }.build()
        return _ArrowClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowClockwise: ImageVector? = null
