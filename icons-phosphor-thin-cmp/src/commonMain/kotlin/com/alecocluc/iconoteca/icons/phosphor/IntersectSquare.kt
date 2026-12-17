package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.IntersectSquare: ImageVector
    get() {
        if (_IntersectSquare != null) {
            return _IntersectSquare!!
        }
        _IntersectSquare = ImageVector.Builder(
            name = "IntersectSquare",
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
                moveTo(44f, 156f)
                verticalLineTo(44f)
                horizontalLineTo(156f)
                verticalLineTo(92f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(60f)
                close()
                moveToRelative(56f, -50.34f)
                lineTo(150.34f, 156f)
                horizontalLineTo(100f)
                close()
                moveToRelative(56f, 44.68f)
                lineTo(105.66f, 100f)
                horizontalLineTo(156f)
                close()
                moveTo(212f, 212f)
                horizontalLineTo(100f)
                verticalLineTo(164f)
                horizontalLineToRelative(60f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(100f)
                horizontalLineToRelative(48f)
                close()
            }
        }.build()
        return _IntersectSquare!!
    }

@Suppress("ObjectPropertyName")
private var _IntersectSquare: ImageVector? = null
