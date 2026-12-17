package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ListPlus: ImageVector
    get() {
        if (_ListPlus != null) {
            return _ListPlus!!
        }
        _ListPlus = ImageVector.Builder(
            name = "ListPlus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 72f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcTo(8f, 8f, 0f, false, true, 32f, 72f)
                close()
                moveToRelative(8f, 72f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(16f)
                arcTo(8f, 8f, 0f, false, false, 40f, 144f)
                close()
                moveToRelative(112f, 32f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(184f)
                arcTo(8f, 8f, 0f, false, false, 152f, 176f)
                close()
                moveToRelative(80f, 8f)
                horizontalLineTo(216f)
                verticalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(16f)
                horizontalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(200f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _ListPlus!!
    }

@Suppress("ObjectPropertyName")
private var _ListPlus: ImageVector? = null
