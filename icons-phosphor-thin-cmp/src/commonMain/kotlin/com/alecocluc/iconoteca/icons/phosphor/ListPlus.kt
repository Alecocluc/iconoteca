package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ListPlus: ImageVector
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
                moveTo(36f, 64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(40f)
                arcTo(4f, 4f, 0f, false, true, 36f, 64f)
                close()
                moveToRelative(4f, 68f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveToRelative(104f, 56f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(88f, 0f)
                horizontalLineTo(212f)
                verticalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(20f)
                horizontalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(196f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
        }.build()
        return _ListPlus!!
    }

@Suppress("ObjectPropertyName")
private var _ListPlus: ImageVector? = null
