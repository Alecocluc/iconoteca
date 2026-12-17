package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.DotsSixVertical: ImageVector
    get() {
        if (_DotsSixVertical != null) {
            return _DotsSixVertical!!
        }
        _DotsSixVertical = ImageVector.Builder(
            name = "DotsSixVertical",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 16f)
                horizontalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 48f, 32f)
                verticalLineTo(224f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 192f, 16f)
                close()
                moveTo(100f, 200f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 100f, 200f)
                close()
                moveToRelative(0f, -60f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 100f, 140f)
                close()
                moveToRelative(0f, -60f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 100f, 80f)
                close()
                moveToRelative(56f, 120f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 156f, 200f)
                close()
                moveToRelative(0f, -60f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 156f, 140f)
                close()
                moveToRelative(0f, -60f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 156f, 80f)
                close()
            }
        }.build()
        return _DotsSixVertical!!
    }

@Suppress("ObjectPropertyName")
private var _DotsSixVertical: ImageVector? = null
