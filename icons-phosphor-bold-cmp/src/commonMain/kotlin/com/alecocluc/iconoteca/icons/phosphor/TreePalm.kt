package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TreePalm: ImageVector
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
                moveTo(240.69f, 50.47f)
                arcToRelative(70.87f, 70.87f, 0f, false, false, -103.54f, 0f)
                arcTo(76.58f, 76.58f, 0f, false, false, 128f, 62.19f)
                arcToRelative(76.58f, 76.58f, 0f, false, false, -9.15f, -11.72f)
                arcToRelative(70.87f, 70.87f, 0f, false, false, -103.54f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 3.9f, 19.28f)
                lineTo(66f, 90.12f)
                arcToRelative(75.45f, 75.45f, 0f, false, false, -43.43f, 89f)
                arcToRelative(12f, 12f, 0f, false, false, 18.85f, 6.41f)
                lineTo(116f, 128.75f)
                verticalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(128.75f)
                lineToRelative(74.54f, 56.79f)
                arcToRelative(12f, 12f, 0f, false, false, 18.85f, -6.41f)
                arcToRelative(75.45f, 75.45f, 0f, false, false, -43.43f, -89f)
                lineToRelative(46.83f, -20.37f)
                arcToRelative(12f, 12f, 0f, false, false, 3.9f, -19.28f)
                close()
                moveTo(67.08f, 52f)
                arcToRelative(47.16f, 47.16f, 0f, false, true, 34.38f, 15f)
                arcTo(52.41f, 52.41f, 0f, false, true, 112.3f, 84.08f)
                lineTo(48f, 56.1f)
                arcTo(46.28f, 46.28f, 0f, false, true, 67.08f, 52f)
                close()
                moveTo(44.39f, 153.15f)
                arcToRelative(51.72f, 51.72f, 0f, false, true, 38.14f, -43.38f)
                arcTo(52.83f, 52.83f, 0f, false, true, 96.09f, 108f)
                arcToRelative(50.4f, 50.4f, 0f, false, true, 7f, 0.47f)
                close()
                moveTo(205f, 133.81f)
                arcToRelative(51.14f, 51.14f, 0f, false, true, 6.57f, 19.34f)
                lineTo(153f, 108.46f)
                arcToRelative(52.21f, 52.21f, 0f, false, true, 20.51f, 1.31f)
                arcTo(51.61f, 51.61f, 0f, false, true, 205f, 133.81f)
                close()
                moveTo(143.7f, 84.08f)
                arcTo(52.41f, 52.41f, 0f, false, true, 154.54f, 67f)
                arcToRelative(47.16f, 47.16f, 0f, false, true, 34.38f, -15f)
                arcTo(46.28f, 46.28f, 0f, false, true, 208f, 56.1f)
                close()
            }
        }.build()
        return _TreePalm!!
    }

@Suppress("ObjectPropertyName")
private var _TreePalm: ImageVector? = null
