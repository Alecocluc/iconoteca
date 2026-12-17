package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PaintBrushHousehold: ImageVector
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
                moveTo(233.47f, 22.53f)
                arcToRelative(36f, 36f, 0f, false, false, -50.91f, 0f)
                curveToRelative(-0.16f, 0.15f, -0.3f, 0.31f, -0.45f, 0.47f)
                lineTo(130f, 81f)
                lineToRelative(-6.22f, -6.21f)
                arcToRelative(28f, 28f, 0f, false, false, -39.6f, 0f)
                lineTo(7.52f, 151.51f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 17f)
                lineToRelative(80f, 80f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineToRelative(76.7f, -76.7f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, -39.6f)
                lineTo(175f, 126f)
                lineToRelative(58f, -52.08f)
                curveToRelative(0.16f, -0.15f, 0.32f, -0.29f, 0.47f, -0.45f)
                arcTo(36f, 36f, 0f, false, false, 233.47f, 22.53f)
                close()
                moveTo(96f, 223f)
                lineTo(85f, 212f)
                lineToRelative(19.51f, -19.52f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                lineTo(68f, 195f)
                lineToRelative(-7f, -7f)
                lineToRelative(19.51f, -19.52f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                lineTo(44f, 171f)
                lineTo(33f, 160f)
                lineToRelative(39f, -39f)
                lineToRelative(63f, 63f)
                close()
                moveTo(216.69f, 56.28f)
                lineToRelative(-60.9f, 54.65f)
                arcToRelative(20f, 20f, 0f, false, false, -0.78f, 29f)
                lineToRelative(9.2f, 9.2f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                lineTo(152f, 167f)
                lineTo(89f, 104f)
                lineToRelative(12.2f, -12.2f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                lineTo(116f, 101f)
                arcToRelative(20f, 20f, 0f, false, false, 29f, -0.78f)
                lineToRelative(54.65f, -60.9f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                close()
            }
        }.build()
        return _PaintBrushHousehold!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrushHousehold: ImageVector? = null
