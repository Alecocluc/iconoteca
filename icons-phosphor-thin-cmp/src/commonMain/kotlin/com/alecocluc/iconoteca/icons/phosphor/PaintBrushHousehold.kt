package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PaintBrushHousehold: ImageVector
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
                moveTo(227.8f, 28.2f)
                arcToRelative(28f, 28f, 0f, false, false, -39.6f, 0f)
                lineToRelative(-0.15f, 0.16f)
                lineToRelative(-54.9f, 61.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.81f, 0.16f)
                lineToRelative(-9.2f, -9.2f)
                arcToRelative(20f, 20f, 0f, false, false, -28.28f, 0f)
                lineTo(13.17f, 157.17f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 5.66f)
                lineToRelative(80f, 80f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 0f)
                lineToRelative(76.68f, -76.69f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, -28.28f)
                lineToRelative(-9.2f, -9.2f)
                arcToRelative(4f, 4f, 0f, false, true, -1.17f, -2.94f)
                arcToRelative(4f, 4f, 0f, false, true, 1.33f, -2.87f)
                lineTo(227.64f, 68f)
                lineToRelative(0.16f, -0.15f)
                arcTo(28f, 28f, 0f, false, false, 227.8f, 28.2f)
                close()
                moveTo(96f, 234.34f)
                lineTo(73.66f, 212f)
                lineToRelative(25.17f, -25.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, -5.66f)
                lineTo(68f, 206.34f)
                lineTo(49.66f, 188f)
                lineToRelative(25.17f, -25.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, -5.66f)
                lineTo(44f, 182.34f)
                lineTo(21.66f, 160f)
                lineTo(72f, 109.66f)
                lineTo(146.34f, 184f)
                close()
                moveTo(222.21f, 62.07f)
                lineTo(161.12f, 116.9f)
                arcToRelative(12f, 12f, 0f, false, false, -0.46f, 17.41f)
                lineToRelative(9.2f, 9.2f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 17f)
                lineTo(152f, 178.34f)
                lineTo(77.66f, 104f)
                lineTo(95.51f, 86.14f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 0f)
                lineToRelative(9.2f, 9.2f)
                arcToRelative(12f, 12f, 0f, false, false, 17.41f, -0.46f)
                lineToRelative(54.83f, -61.09f)
                arcToRelative(20f, 20f, 0f, false, true, 28.28f, 28.28f)
                close()
            }
        }.build()
        return _PaintBrushHousehold!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrushHousehold: ImageVector? = null
