package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ExcludeSquare: ImageVector
    get() {
        if (_ExcludeSquare != null) {
            return _ExcludeSquare!!
        }
        _ExcludeSquare = ImageVector.Builder(
            name = "ExcludeSquare",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(96f, 96f)
                verticalLineToRelative(64f)
                horizontalLineTo(40f)
                verticalLineTo(40f)
                horizontalLineTo(160f)
                verticalLineTo(96f)
                close()
                moveToRelative(64f, 0f)
                verticalLineToRelative(64f)
                horizontalLineTo(96f)
                verticalLineToRelative(56f)
                horizontalLineTo(216f)
                verticalLineTo(96f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 88f)
                horizontalLineTo(168f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(88f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(96f)
                arcTo(8f, 8f, 0f, false, false, 216f, 88f)
                close()
                moveTo(48f, 152f)
                verticalLineTo(48f)
                horizontalLineTo(152f)
                verticalLineTo(88f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(56f)
                close()
                moveToRelative(104f, -48f)
                verticalLineToRelative(48f)
                horizontalLineTo(104f)
                verticalLineTo(104f)
                close()
                moveToRelative(56f, 104f)
                horizontalLineTo(104f)
                verticalLineTo(168f)
                horizontalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(104f)
                horizontalLineToRelative(40f)
                close()
            }
        }.build()
        return _ExcludeSquare!!
    }

@Suppress("ObjectPropertyName")
private var _ExcludeSquare: ImageVector? = null
