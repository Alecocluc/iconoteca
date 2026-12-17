package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Layout: ImageVector
    get() {
        if (_Layout != null) {
            return _Layout!!
        }
        _Layout = ImageVector.Builder(
            name = "Layout",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(104f, 104f)
                verticalLineTo(208f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(104f)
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
                moveToRelative(0f, 16f)
                verticalLineTo(96f)
                horizontalLineTo(40f)
                verticalLineTo(56f)
                close()
                moveTo(40f, 112f)
                horizontalLineTo(96f)
                verticalLineToRelative(88f)
                horizontalLineTo(40f)
                close()
                moveToRelative(176f, 88f)
                horizontalLineTo(112f)
                verticalLineTo(112f)
                horizontalLineTo(216f)
                verticalLineToRelative(88f)
                close()
            }
        }.build()
        return _Layout!!
    }

@Suppress("ObjectPropertyName")
private var _Layout: ImageVector? = null
