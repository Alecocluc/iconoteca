package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CircleHalf: ImageVector
    get() {
        if (_CircleHalf != null) {
            return _CircleHalf!!
        }
        _CircleHalf = ImageVector.Builder(
            name = "CircleHalf",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(4f, 8.09f)
                arcToRelative(91.58f, 91.58f, 0f, false, true, 24f, 4.27f)
                verticalLineTo(215.64f)
                arcToRelative(91.58f, 91.58f, 0f, false, true, -24f, 4.27f)
                close()
                moveToRelative(32f, 7.25f)
                arcToRelative(92.21f, 92.21f, 0f, false, true, 24f, 15f)
                verticalLineTo(197.69f)
                arcToRelative(92.21f, 92.21f, 0f, false, true, -24f, 15f)
                close()
                moveTo(36f, 128f)
                arcToRelative(92.11f, 92.11f, 0f, false, true, 88f, -91.91f)
                verticalLineTo(219.91f)
                arcTo(92.11f, 92.11f, 0f, false, true, 36f, 128f)
                close()
                moveToRelative(160f, 61.9f)
                verticalLineTo(66.1f)
                arcToRelative(91.83f, 91.83f, 0f, false, true, 0f, 123.8f)
                close()
            }
        }.build()
        return _CircleHalf!!
    }

@Suppress("ObjectPropertyName")
private var _CircleHalf: ImageVector? = null
