package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.SkipBack: ImageVector
    get() {
        if (_SkipBack != null) {
            return _SkipBack!!
        }
        _SkipBack = ImageVector.Builder(
            name = "SkipBack",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(199.81f, 34f)
                arcToRelative(16f, 16f, 0f, false, false, -16.24f, 0.43f)
                lineTo(64f, 109.23f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(146.77f)
                lineToRelative(119.57f, 74.78f)
                arcTo(15.95f, 15.95f, 0f, false, false, 208f, 208.12f)
                verticalLineTo(47.88f)
                arcTo(15.86f, 15.86f, 0f, false, false, 199.81f, 34f)
                close()
                moveTo(192f, 208f)
                lineTo(64.16f, 128f)
                lineTo(192f, 48.07f)
                close()
            }
        }.build()
        return _SkipBack!!
    }

@Suppress("ObjectPropertyName")
private var _SkipBack: ImageVector? = null
