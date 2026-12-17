package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PaintBrushHousehold: ImageVector
    get() {
        if (_PaintBrushHousehold != null) {
            return _PaintBrushHousehold!!
        }
        _PaintBrushHousehold = ImageVector.Builder(
            name = "PaintBrushHousehold",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.23f, 26.77f)
                arcToRelative(30.05f, 30.05f, 0f, false, false, -42.43f, 0f)
                lineToRelative(-0.23f, 0.24f)
                lineToRelative(-54.9f, 61.18f)
                arcToRelative(2f, 2f, 0f, false, true, -1.44f, 0.66f)
                arcToRelative(1.93f, 1.93f, 0f, false, true, -1.46f, -0.59f)
                lineToRelative(-9.21f, -9.2f)
                arcToRelative(22f, 22f, 0f, false, false, -31.11f, 0f)
                lineTo(11.76f, 155.75f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 8.49f)
                lineToRelative(80f, 80f)
                arcToRelative(6f, 6f, 0f, false, false, 8.49f, 0f)
                lineToRelative(76.69f, -76.69f)
                arcToRelative(22f, 22f, 0f, false, false, 0f, -31.11f)
                lineToRelative(-9.2f, -9.21f)
                arcToRelative(2f, 2f, 0f, false, true, -0.59f, -1.46f)
                arcToRelative(2f, 2f, 0f, false, true, 0.66f, -1.44f)
                lineTo(229f, 69.43f)
                lineToRelative(0.24f, -0.23f)
                arcTo(30.05f, 30.05f, 0f, false, false, 229.23f, 26.77f)
                close()
                moveTo(96f, 231.51f)
                lineTo(76.49f, 212f)
                lineToRelative(23.76f, -23.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.49f, -8.49f)
                lineTo(68f, 203.51f)
                lineTo(52.49f, 188f)
                lineToRelative(23.76f, -23.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.49f, -8.49f)
                lineTo(44f, 179.51f)
                lineTo(24.49f, 160f)
                lineTo(72f, 112.48f)
                lineTo(143.52f, 184f)
                close()
                moveTo(220.85f, 60.61f)
                lineToRelative(-61f, 54.79f)
                arcToRelative(14f, 14f, 0f, false, false, -0.55f, 20.32f)
                lineToRelative(9.2f, 9.2f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, 14.15f)
                lineTo(152f, 175.51f)
                lineTo(80.49f, 104f)
                lineTo(96.93f, 87.55f)
                arcToRelative(10f, 10f, 0f, false, true, 14.15f, 0f)
                lineToRelative(9.2f, 9.2f)
                arcToRelative(14f, 14f, 0f, false, false, 20.32f, -0.55f)
                horizontalLineToRelative(0f)
                lineToRelative(54.79f, -61f)
                arcToRelative(18f, 18f, 0f, false, true, 25.46f, 25.46f)
                close()
            }
        }.build()
        return _PaintBrushHousehold!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrushHousehold: ImageVector? = null
