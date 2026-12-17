package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ImageSquare: ImageVector
    get() {
        if (_ImageSquare != null) {
            return _ImageSquare!!
        }
        _ImageSquare = ImageVector.Builder(
            name = "ImageSquare",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 36f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 48f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 208f, 36f)
                close()
                moveTo(44f, 208f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(87f)
                lineToRelative(-31.51f, -31.52f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineTo(55f, 212f)
                horizontalLineTo(48f)
                arcTo(4f, 4f, 0f, false, true, 44f, 208f)
                close()
                moveToRelative(164f, 4f)
                horizontalLineTo(66.34f)
                lineTo(169.17f, 109.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                lineTo(212f, 146.34f)
                verticalLineTo(208f)
                arcTo(4f, 4f, 0f, false, true, 208f, 212f)
                close()
                moveTo(96f, 116f)
                arcTo(20f, 20f, 0f, true, false, 76f, 96f)
                arcTo(20f, 20f, 0f, false, false, 96f, 116f)
                close()
                moveToRelative(0f, -32f)
                arcTo(12f, 12f, 0f, true, true, 84f, 96f)
                arcTo(12f, 12f, 0f, false, true, 96f, 84f)
                close()
            }
        }.build()
        return _ImageSquare!!
    }

@Suppress("ObjectPropertyName")
private var _ImageSquare: ImageVector? = null
