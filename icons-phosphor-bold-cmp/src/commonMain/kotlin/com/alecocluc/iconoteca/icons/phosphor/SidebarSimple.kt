package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SidebarSimple: ImageVector
    get() {
        if (_SidebarSimple != null) {
            return _SidebarSimple!!
        }
        _SidebarSimple = ImageVector.Builder(
            name = "SidebarSimple",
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
                moveTo(44f, 60f)
                horizontalLineTo(76f)
                verticalLineTo(196f)
                horizontalLineTo(44f)
                close()
                moveTo(212f, 196f)
                horizontalLineTo(100f)
                verticalLineTo(60f)
                horizontalLineTo(212f)
                close()
            }
        }.build()
        return _SidebarSimple!!
    }

@Suppress("ObjectPropertyName")
private var _SidebarSimple: ImageVector? = null
