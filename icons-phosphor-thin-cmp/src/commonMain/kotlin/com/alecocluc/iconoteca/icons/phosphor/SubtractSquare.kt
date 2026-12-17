package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SubtractSquare: ImageVector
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
            ) {
                moveTo(216f, 92f)
                horizontalLineTo(164f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(92f)
                verticalLineToRelative(52f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(96f)
                arcTo(4f, 4f, 0f, false, false, 216f, 92f)
                close()
                moveTo(161.66f, 212f)
                lineToRelative(-48f, -48f)
                horizontalLineToRelative(44.68f)
                lineToRelative(48f, 48f)
                close()
                moveTo(164f, 158.34f)
                verticalLineTo(113.66f)
                lineToRelative(48f, 48f)
                verticalLineToRelative(44.68f)
                close()
                moveTo(212f, 100f)
                verticalLineToRelative(50.34f)
                lineToRelative(-48f, -48f)
                verticalLineTo(100f)
                close()
                moveTo(44f, 44f)
                horizontalLineTo(156f)
                verticalLineTo(156f)
                horizontalLineTo(44f)
                close()
                moveToRelative(56f, 120f)
                horizontalLineToRelative(2.34f)
                lineToRelative(48f, 48f)
                horizontalLineTo(100f)
                close()
            }
        }.build()
        return _SubtractSquare!!
    }

@Suppress("ObjectPropertyName")
private var _SubtractSquare: ImageVector? = null
