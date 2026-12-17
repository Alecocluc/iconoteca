package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Outline.LayersHalf: ImageVector
    get() {
        if (_LayersHalf != null) {
            return _LayersHalf!!
        }
        _LayersHalf = ImageVector.Builder(
            name = "LayersHalf",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.235f, 1.559f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, 0f)
                lineToRelative(-7.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.882f)
                lineTo(3.188f, 8f)
                lineTo(0.264f, 9.559f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.882f)
                lineToRelative(7.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.47f, 0f)
                lineToRelative(7.5f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.882f)
                lineTo(12.813f, 8f)
                lineToRelative(2.922f, -1.559f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.882f)
                close()
                moveTo(8f, 9.433f)
                lineTo(1.562f, 6f)
                lineTo(8f, 2.567f)
                lineTo(14.438f, 6f)
                close()
            }
        }.build()
        return _LayersHalf!!
    }

@Suppress("ObjectPropertyName")
private var _LayersHalf: ImageVector? = null
