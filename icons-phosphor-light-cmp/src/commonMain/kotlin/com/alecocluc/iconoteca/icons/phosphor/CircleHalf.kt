package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CircleHalf: ImageVector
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
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(6f, 12.2f)
                arcToRelative(89.86f, 89.86f, 0f, false, true, 20f, 3.63f)
                verticalLineTo(214.17f)
                arcToRelative(89.86f, 89.86f, 0f, false, true, -20f, 3.63f)
                close()
                moveToRelative(32f, 8.23f)
                arcToRelative(90.48f, 90.48f, 0f, false, true, 20f, 12.81f)
                verticalLineTo(196.76f)
                arcToRelative(90.48f, 90.48f, 0f, false, true, -20f, 12.81f)
                close()
                moveTo(38f, 128f)
                arcToRelative(90.12f, 90.12f, 0f, false, true, 84f, -89.8f)
                verticalLineTo(217.8f)
                arcTo(90.12f, 90.12f, 0f, false, true, 38f, 128f)
                close()
                moveToRelative(160f, 56.5f)
                verticalLineTo(71.5f)
                arcToRelative(89.81f, 89.81f, 0f, false, true, 0f, 113f)
                close()
            }
        }.build()
        return _CircleHalf!!
    }

@Suppress("ObjectPropertyName")
private var _CircleHalf: ImageVector? = null
