package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.AlignCenterVertical: ImageVector
    get() {
        if (_AlignCenterVertical != null) {
            return _AlignCenterVertical!!
        }
        _AlignCenterVertical = ImageVector.Builder(
            name = "AlignCenterVertical",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(208f)
                verticalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(152f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(136f)
                horizontalLineTo(120f)
                verticalLineToRelative(72f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(64f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(136f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(48f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, true, 64f, 32f)
                horizontalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineToRelative(72f)
                horizontalLineToRelative(16f)
                verticalLineTo(72f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                horizontalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineToRelative(48f)
                horizontalLineToRelative(16f)
                arcTo(8f, 8f, 0f, false, true, 232f, 128f)
                close()
            }
        }.build()
        return _AlignCenterVertical!!
    }

@Suppress("ObjectPropertyName")
private var _AlignCenterVertical: ImageVector? = null
