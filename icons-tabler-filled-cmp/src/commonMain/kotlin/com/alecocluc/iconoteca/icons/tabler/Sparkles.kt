package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Filled.Sparkles: ImageVector
    get() {
        if (_Sparkles != null) {
            return _Sparkles!!
        }
        _Sparkles = ImageVector.Builder(
            name = "Sparkles",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 19f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                curveToRelative(0f, -1.333f, 2f, -1.333f, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                curveToRelative(1.333f, 0f, 1.333f, 2f, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                curveToRelative(0f, 1.333f, -2f, 1.333f, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 11f)
                arcToRelative(5f, 5f, 0f, false, false, 5f, -5f)
                curveToRelative(0f, -1.333f, 2f, -1.333f, 2f, 0f)
                arcToRelative(5f, 5f, 0f, false, false, 5f, 5f)
                curveToRelative(1.333f, 0f, 1.333f, 2f, 0f, 2f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                curveToRelative(-1.333f, 0f, -1.333f, -2f, 0f, -2f)
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                curveToRelative(0f, -1.333f, 2f, -1.333f, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                curveToRelative(1.333f, 0f, 1.333f, 2f, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                curveToRelative(0f, 1.333f, -2f, 1.333f, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
            }
        }.build()
        return _Sparkles!!
    }

@Suppress("ObjectPropertyName")
private var _Sparkles: ImageVector? = null
