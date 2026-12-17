package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SelectionBackground: ImageVector
    get() {
        if (_SelectionBackground != null) {
            return _SelectionBackground!!
        }
        _SelectionBackground = ImageVector.Builder(
            name = "SelectionBackground",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 84f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 96f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(96f)
                arcTo(12f, 12f, 0f, false, false, 160f, 84f)
                close()
                moveToRelative(4f, 124f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(140f, 40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(144f)
                arcTo(4f, 4f, 0f, false, true, 140f, 40f)
                close()
                moveToRelative(80f, 8f)
                verticalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineToRelative(-8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(8f)
                arcTo(12f, 12f, 0f, false, true, 220f, 48f)
                close()
                moveToRelative(0f, 48f)
                verticalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(0f, 56f)
                verticalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineToRelative(-8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineToRelative(-8f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveTo(84f, 56f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, true, 96f, 36f)
                horizontalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
            }
        }.build()
        return _SelectionBackground!!
    }

@Suppress("ObjectPropertyName")
private var _SelectionBackground: ImageVector? = null
