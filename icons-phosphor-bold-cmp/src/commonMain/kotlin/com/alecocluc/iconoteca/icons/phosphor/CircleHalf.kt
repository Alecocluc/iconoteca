package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CircleHalf: ImageVector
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
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(12f, 24.87f)
                arcToRelative(83.53f, 83.53f, 0f, false, true, 24f, 7.25f)
                verticalLineTo(203.88f)
                arcToRelative(83.53f, 83.53f, 0f, false, true, -24f, 7.25f)
                close()
                moveTo(44f, 128f)
                arcToRelative(84.12f, 84.12f, 0f, false, true, 72f, -83.13f)
                verticalLineTo(211.13f)
                arcTo(84.12f, 84.12f, 0f, false, true, 44f, 128f)
                close()
                moveToRelative(144f, 58.71f)
                verticalLineTo(69.29f)
                arcToRelative(83.81f, 83.81f, 0f, false, true, 0f, 117.42f)
                close()
            }
        }.build()
        return _CircleHalf!!
    }

@Suppress("ObjectPropertyName")
private var _CircleHalf: ImageVector? = null
