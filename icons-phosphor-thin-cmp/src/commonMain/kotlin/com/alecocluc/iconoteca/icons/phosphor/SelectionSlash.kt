package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SelectionSlash: ImageVector
    get() {
        if (_SelectionSlash != null) {
            return _SelectionSlash!!
        }
        _SelectionSlash = ImageVector.Builder(
            name = "SelectionSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(108f, 40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(112f)
                arcTo(4f, 4f, 0f, false, true, 108f, 40f)
                close()
                moveToRelative(36f, 172f)
                horizontalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(208f, 36f)
                horizontalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(24f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 208f, 36f)
                close()
                moveToRelative(8f, 72f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(112f)
                arcTo(4f, 4f, 0f, false, false, 216f, 108f)
                close()
                moveTo(40f, 148f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(32f)
                arcTo(4f, 4f, 0f, false, false, 40f, 148f)
                close()
                moveToRelative(32f, 64f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(51f, 37.31f)
                arcTo(4f, 4f, 0f, false, false, 45f, 42.69f)
                lineToRelative(160f, 176f)
                arcToRelative(4f, 4f, 0f, true, false, 5.92f, -5.38f)
                close()
            }
        }.build()
        return _SelectionSlash!!
    }

@Suppress("ObjectPropertyName")
private var _SelectionSlash: ImageVector? = null
