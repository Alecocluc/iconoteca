package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Outline.HexagonHalf: ImageVector
    get() {
        if (_HexagonHalf != null) {
            return _HexagonHalf!!
        }
        _HexagonHalf = ImageVector.Builder(
            name = "HexagonHalf",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 4.577f)
                verticalLineToRelative(6.846f)
                lineTo(8f, 15f)
                verticalLineTo(1f)
                close()
                moveTo(8.5f, 0.134f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 0f)
                lineToRelative(-6f, 3.577f)
                arcToRelative(1f, 1f, 0f, false, false, -0.5f, 0.866f)
                verticalLineToRelative(6.846f)
                arcToRelative(1f, 1f, 0f, false, false, 0.5f, 0.866f)
                lineToRelative(6f, 3.577f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 0f)
                lineToRelative(6f, -3.577f)
                arcToRelative(1f, 1f, 0f, false, false, 0.5f, -0.866f)
                verticalLineTo(4.577f)
                arcToRelative(1f, 1f, 0f, false, false, -0.5f, -0.866f)
                close()
            }
        }.build()
        return _HexagonHalf!!
    }

@Suppress("ObjectPropertyName")
private var _HexagonHalf: ImageVector? = null
