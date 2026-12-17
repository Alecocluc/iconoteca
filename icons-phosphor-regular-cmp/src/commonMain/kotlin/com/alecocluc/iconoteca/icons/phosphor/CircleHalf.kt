package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.CircleHalf: ImageVector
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
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(8f, 16.37f)
                arcToRelative(86.4f, 86.4f, 0f, false, true, 16f, 3f)
                verticalLineTo(212.67f)
                arcToRelative(86.4f, 86.4f, 0f, false, true, -16f, 3f)
                close()
                moveToRelative(32f, 9.26f)
                arcToRelative(87.81f, 87.81f, 0f, false, true, 16f, 10.54f)
                verticalLineTo(195.83f)
                arcToRelative(87.81f, 87.81f, 0f, false, true, -16f, 10.54f)
                close()
                moveTo(40f, 128f)
                arcToRelative(88.11f, 88.11f, 0f, false, true, 80f, -87.63f)
                verticalLineTo(215.63f)
                arcTo(88.11f, 88.11f, 0f, false, true, 40f, 128f)
                close()
                moveToRelative(160f, 50.54f)
                verticalLineTo(77.46f)
                arcToRelative(87.82f, 87.82f, 0f, false, true, 0f, 101.08f)
                close()
            }
        }.build()
        return _CircleHalf!!
    }

@Suppress("ObjectPropertyName")
private var _CircleHalf: ImageVector? = null
