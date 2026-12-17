package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.SelectionPlus: ImageVector
    get() {
        if (_SelectionPlus != null) {
            return _SelectionPlus!!
        }
        _SelectionPlus = ImageVector.Builder(
            name = "SelectionPlus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 32f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
                moveTo(56f, 72f)
                arcTo(16f, 16f, 0f, false, true, 72f, 56f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(72f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(56f, 112f)
                horizontalLineTo(72f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(32f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveTo(128f, 64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(32f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(72f)
                horizontalLineTo(136f)
                arcTo(8f, 8f, 0f, false, true, 128f, 64f)
                close()
                moveToRelative(72f, 120f)
                horizontalLineTo(184f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(184f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(16f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
            }
        }.build()
        return _SelectionPlus!!
    }

@Suppress("ObjectPropertyName")
private var _SelectionPlus: ImageVector? = null
