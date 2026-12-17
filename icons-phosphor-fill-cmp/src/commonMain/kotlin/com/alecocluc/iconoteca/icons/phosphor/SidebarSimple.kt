package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.SidebarSimple: ImageVector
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
                moveTo(216f, 40f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 216f, 40f)
                close()
                moveToRelative(0f, 160f)
                horizontalLineTo(88f)
                verticalLineTo(56f)
                horizontalLineTo(216f)
                verticalLineTo(200f)
                close()
            }
        }.build()
        return _SidebarSimple!!
    }

@Suppress("ObjectPropertyName")
private var _SidebarSimple: ImageVector? = null
