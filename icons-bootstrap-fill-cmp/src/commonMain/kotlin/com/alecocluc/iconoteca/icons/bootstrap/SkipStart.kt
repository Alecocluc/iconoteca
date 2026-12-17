package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Fill.SkipStart: ImageVector
    get() {
        if (_SkipStart != null) {
            return _SkipStart!!
        }
        _SkipStart = ImageVector.Builder(
            name = "SkipStart",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(3.248f)
                lineToRelative(6.267f, -3.636f)
                curveToRelative(0.54f, -0.313f, 1.232f, 0.066f, 1.232f, 0.696f)
                verticalLineToRelative(7.384f)
                curveToRelative(0f, 0.63f, -0.692f, 1.01f, -1.232f, 0.697f)
                lineTo(5f, 8.753f)
                verticalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
            }
        }.build()
        return _SkipStart!!
    }

@Suppress("ObjectPropertyName")
private var _SkipStart: ImageVector? = null
