package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SkipBack: ImageVector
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
                moveTo(201.75f, 30.52f)
                arcToRelative(20f, 20f, 0f, false, false, -20.3f, 0.53f)
                lineTo(68f, 102f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(154f)
                lineToRelative(113.45f, 71f)
                arcTo(20f, 20f, 0f, false, false, 212f, 208.12f)
                verticalLineTo(47.88f)
                arcTo(19.86f, 19.86f, 0f, false, false, 201.75f, 30.52f)
                close()
                moveTo(188f, 200.73f)
                lineTo(71.7f, 128f)
                lineTo(188f, 55.27f)
                close()
            }
        }.build()
        return _SkipBack!!
    }

@Suppress("ObjectPropertyName")
private var _SkipBack: ImageVector? = null
