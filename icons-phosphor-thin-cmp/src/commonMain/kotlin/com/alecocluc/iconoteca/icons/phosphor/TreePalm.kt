package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TreePalm: ImageVector
    get() {
        if (_TreePalm != null) {
            return _TreePalm!!
        }
        _TreePalm = ImageVector.Builder(
            name = "TreePalm",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(234.9f, 56f)
                arcToRelative(62.86f, 62.86f, 0f, false, false, -92f, 0f)
                arcTo(68.16f, 68.16f, 0f, false, false, 128f, 80.44f)
                arcToRelative(68.16f, 68.16f, 0f, false, false, -15f, -24.45f)
                arcTo(62.86f, 62.86f, 0f, false, false, 21.1f, 56f)
                arcToRelative(4f, 4f, 0f, false, false, 1.3f, 6.42f)
                lineTo(90.86f, 92.2f)
                arcToRelative(68.66f, 68.66f, 0f, false, false, -12.45f, 2.11f)
                arcToRelative(67.49f, 67.49f, 0f, false, false, -41.28f, 31.46f)
                arcTo(66.72f, 66.72f, 0f, false, false, 30.33f, 177f)
                arcToRelative(4f, 4f, 0f, false, false, 2.57f, 2.75f)
                arcToRelative(4.1f, 4.1f, 0f, false, false, 1.29f, 0.21f)
                arcToRelative(4f, 4f, 0f, false, false, 2.43f, -0.82f)
                lineTo(124f, 112.6f)
                verticalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(112.6f)
                lineToRelative(87.38f, 66.58f)
                arcToRelative(4f, 4f, 0f, false, false, 2.43f, 0.82f)
                arcToRelative(4.1f, 4.1f, 0f, false, false, 1.29f, -0.21f)
                arcToRelative(4f, 4f, 0f, false, false, 2.57f, -2.75f)
                arcToRelative(66.72f, 66.72f, 0f, false, false, -6.8f, -51.27f)
                arcToRelative(67.49f, 67.49f, 0f, false, false, -41.28f, -31.46f)
                arcToRelative(68.66f, 68.66f, 0f, false, false, -12.45f, -2.11f)
                lineTo(233.6f, 62.41f)
                arcTo(4f, 4f, 0f, false, false, 234.9f, 56f)
                close()
                moveTo(67.08f, 44f)
                arcToRelative(55.13f, 55.13f, 0f, false, true, 40.18f, 17.5f)
                arcTo(60.86f, 60.86f, 0f, false, true, 123.7f, 97.77f)
                lineTo(31.12f, 57.48f)
                arcTo(54.75f, 54.75f, 0f, false, true, 67.08f, 44f)
                close()
                moveTo(36.77f, 169f)
                arcTo(58.72f, 58.72f, 0f, false, true, 44f, 129.79f)
                arcTo(59.57f, 59.57f, 0f, false, true, 80.47f, 102f)
                arcTo(61f, 61f, 0f, false, true, 96.1f, 100f)
                arcToRelative(59.71f, 59.71f, 0f, false, true, 24.41f, 5.22f)
                close()
                moveTo(212f, 129.79f)
                arcTo(58.72f, 58.72f, 0f, false, true, 219.23f, 169f)
                lineTo(135.49f, 105.2f)
                arcTo(60.24f, 60.24f, 0f, false, true, 212f, 129.79f)
                close()
                moveToRelative(-79.66f, -32f)
                arcTo(60.86f, 60.86f, 0f, false, true, 148.74f, 61.5f)
                arcToRelative(54.8f, 54.8f, 0f, false, true, 76.14f, -4f)
                close()
            }
        }.build()
        return _TreePalm!!
    }

@Suppress("ObjectPropertyName")
private var _TreePalm: ImageVector? = null
