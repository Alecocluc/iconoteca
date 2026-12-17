package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Sidebar: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(88f, 48f)
                verticalLineTo(208f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                close()
            }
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
                moveTo(40f, 152f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(40f)
                verticalLineTo(120f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(40f)
                verticalLineTo(88f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(40f)
                verticalLineTo(56f)
                horizontalLineTo(80f)
                verticalLineTo(200f)
                horizontalLineTo(40f)
                close()
                moveToRelative(176f, 48f)
                horizontalLineTo(96f)
                verticalLineTo(56f)
                horizontalLineTo(216f)
                verticalLineTo(200f)
                close()
            }
        }.build()
        return _Sidebar!!
    }

@Suppress("ObjectPropertyName")
private var _Sidebar: ImageVector? = null
