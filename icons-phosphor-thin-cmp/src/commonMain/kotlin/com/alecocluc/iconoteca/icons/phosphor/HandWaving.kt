package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.HandWaving: ImageVector
    get() {
        if (_HandWaving != null) {
            return _HandWaving!!
        }
        _HandWaving = ImageVector.Builder(
            name = "HandWaving",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188.14f, 31f)
                arcToRelative(4f, 4f, 0f, false, true, 4.9f, -2.83f)
                curveToRelative(14.87f, 4f, 27.1f, 13.17f, 34.42f, 25.86f)
                arcToRelative(4f, 4f, 0f, true, true, -6.92f, 4f)
                curveTo(214.28f, 47.16f, 203.77f, 39.3f, 191f, 35.86f)
                arcTo(4f, 4f, 0f, false, true, 188.14f, 31f)
                close()
                moveTo(77.1f, 228.86f)
                curveToRelative(-9.79f, -7.72f, -17.94f, -17.53f, -25.64f, -30.86f)
                arcToRelative(4f, 4f, 0f, false, false, -6.92f, 4f)
                curveToRelative(8.22f, 14.24f, 17f, 24.77f, 27.61f, 33.14f)
                arcToRelative(4f, 4f, 0f, false, false, 2.47f, 0.86f)
                arcToRelative(4f, 4f, 0f, false, false, 2.48f, -7.14f)
                close()
                moveToRelative(148f, -63.13f)
                arcToRelative(84.09f, 84.09f, 0f, false, true, -81f, 62.29f)
                arcToRelative(84.37f, 84.37f, 0f, false, true, -21.87f, -2.9f)
                arcToRelative(83.41f, 83.41f, 0f, false, true, -51f, -39.13f)
                lineToRelative(-38f, -65.82f)
                arcToRelative(24f, 24f, 0f, false, true, 25.7f, -35.49f)
                lineTo(51.88f, 72.46f)
                arcTo(24f, 24f, 0f, false, true, 92.48f, 47f)
                arcToRelative(24f, 24f, 0f, false, true, 43.61f, -4.64f)
                lineToRelative(19.08f, 33f)
                arcToRelative(24f, 24f, 0f, false, true, 43.56f, -4.54f)
                lineToRelative(18f, 31.18f)
                arcTo(83.43f, 83.43f, 0f, false, true, 225.12f, 165.73f)
                close()
                moveTo(209.8f, 106f)
                lineToRelative(-18f, -31.18f)
                arcToRelative(16f, 16f, 0f, true, false, -27.71f, 16f)
                lineToRelative(10f, 17.32f)
                arcToRelative(4f, 4f, 0f, false, true, -1.46f, 5.47f)
                arcToRelative(36f, 36f, 0f, false, false, -13.18f, 49.17f)
                arcToRelative(4f, 4f, 0f, true, true, -6.93f, 4f)
                arcToRelative(44.07f, 44.07f, 0f, false, true, 12.73f, -58f)
                lineTo(129.16f, 46.31f)
                arcToRelative(16f, 16f, 0f, false, false, -27.71f, 16f)
                lineToRelative(26f, 45f)
                arcToRelative(4f, 4f, 0f, false, true, -6.93f, 4f)
                lineToRelative(-34f, -58.89f)
                arcToRelative(16f, 16f, 0f, true, false, -27.71f, 16f)
                lineToRelative(38f, 65.81f)
                arcToRelative(4f, 4f, 0f, true, true, -6.93f, 4f)
                lineToRelative(-22f, -38.1f)
                arcToRelative(16f, 16f, 0f, true, false, -27.71f, 16f)
                lineToRelative(38f, 65.82f)
                arcTo(76f, 76f, 0f, true, false, 209.8f, 106f)
                close()
            }
        }.build()
        return _HandWaving!!
    }

@Suppress("ObjectPropertyName")
private var _HandWaving: ImageVector? = null
