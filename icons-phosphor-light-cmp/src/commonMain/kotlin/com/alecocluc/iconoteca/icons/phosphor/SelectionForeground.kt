package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SelectionForeground: ImageVector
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
            ) {
                moveTo(62f, 216f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(48f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineToRelative(-8f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(8f)
                arcTo(6f, 6f, 0f, false, true, 62f, 216f)
                close()
                moveToRelative(50f, -6f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(40f, 166f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(144f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(16f)
                arcTo(6f, 6f, 0f, false, false, 40f, 166f)
                close()
                moveToRelative(128f, 28f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-8f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(8f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineToRelative(-8f)
                arcTo(6f, 6f, 0f, false, false, 168f, 194f)
                close()
                moveToRelative(0f, -84f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(96f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineToRelative(-8f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(8f)
                arcTo(6f, 6f, 0f, false, false, 168f, 110f)
                close()
                moveTo(56f, 82f)
                horizontalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 34f, 96f)
                verticalLineToRelative(8f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(96f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(208f, 34f)
                horizontalLineTo(96f)
                arcTo(14f, 14f, 0f, false, false, 82f, 48f)
                verticalLineTo(88f)
                horizontalLineToRelative(0f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(24f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(94f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(160f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(174f)
                verticalLineTo(144f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(24f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(40f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 208f, 34f)
                close()
            }
        }.build()
        return _SelectionForeground!!
    }

@Suppress("ObjectPropertyName")
private var _SelectionForeground: ImageVector? = null
