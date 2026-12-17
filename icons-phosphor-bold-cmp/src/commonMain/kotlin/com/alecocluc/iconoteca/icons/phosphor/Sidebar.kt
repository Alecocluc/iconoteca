package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Sidebar: ImageVector
    get() {
        if (_Sidebar != null) {
            return _Sidebar!!
        }
        _Sidebar = ImageVector.Builder(
            name = "Sidebar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 36f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 56f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 216f, 36f)
                close()
                moveTo(44f, 100f)
                horizontalLineTo(76f)
                verticalLineToRelative(16f)
                horizontalLineTo(44f)
                close()
                moveTo(76f, 60f)
                verticalLineTo(76f)
                horizontalLineTo(44f)
                verticalLineTo(60f)
                close()
                moveTo(44f, 140f)
                horizontalLineTo(76f)
                verticalLineToRelative(56f)
                horizontalLineTo(44f)
                close()
                moveToRelative(168f, 56f)
                horizontalLineTo(100f)
                verticalLineTo(60f)
                horizontalLineTo(212f)
                close()
            }
        }.build()
        return _Sidebar!!
    }

@Suppress("ObjectPropertyName")
private var _Sidebar: ImageVector? = null
