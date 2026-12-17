package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.SelectionForeground: ImageVector
    get() {
        if (_SelectionForeground != null) {
            return _SelectionForeground!!
        }
        _SelectionForeground = ImageVector.Builder(
            name = "SelectionForeground",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(168f, 96f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(160f)
                arcTo(8f, 8f, 0f, false, true, 168f, 96f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 216f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineToRelative(-8f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(8f)
                arcTo(8f, 8f, 0f, false, true, 64f, 216f)
                close()
                moveToRelative(48f, -8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(40f, 168f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(16f)
                arcTo(8f, 8f, 0f, false, false, 40f, 168f)
                close()
                moveToRelative(128f, 24f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(-8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(8f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineToRelative(-8f)
                arcTo(8f, 8f, 0f, false, false, 168f, 192f)
                close()
                moveToRelative(0f, -80f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(96f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineToRelative(-8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(8f)
                arcTo(8f, 8f, 0f, false, false, 168f, 112f)
                close()
                moveTo(56f, 80f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 96f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(96f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(208f, 32f)
                horizontalLineTo(96f)
                arcTo(16f, 16f, 0f, false, false, 80f, 48f)
                verticalLineTo(88f)
                arcToRelative(4.44f, 4.44f, 0f, false, false, 0f, 0.55f)
                arcTo(8f, 8f, 0f, false, false, 88f, 96f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(96f)
                verticalLineTo(48f)
                horizontalLineTo(208f)
                verticalLineTo(160f)
                horizontalLineTo(176f)
                verticalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
            }
        }.build()
        return _SelectionForeground!!
    }

@Suppress("ObjectPropertyName")
private var _SelectionForeground: ImageVector? = null
