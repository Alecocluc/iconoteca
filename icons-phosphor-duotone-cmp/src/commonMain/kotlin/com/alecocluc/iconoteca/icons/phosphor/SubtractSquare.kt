package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.SubtractSquare: ImageVector
    get() {
        if (_SubtractSquare != null) {
            return _SubtractSquare!!
        }
        _SubtractSquare = ImageVector.Builder(
            name = "SubtractSquare",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 96f)
                verticalLineTo(216f)
                horizontalLineTo(96f)
                verticalLineTo(160f)
                horizontalLineToRelative(64f)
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
                moveTo(48f, 48f)
                horizontalLineTo(152f)
                verticalLineTo(152f)
                horizontalLineTo(48f)
                close()
                moveTo(208f, 208f)
                horizontalLineTo(104f)
                verticalLineTo(168f)
                horizontalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(104f)
                horizontalLineToRelative(40f)
                close()
            }
        }.build()
        return _SubtractSquare!!
    }

@Suppress("ObjectPropertyName")
private var _SubtractSquare: ImageVector? = null
