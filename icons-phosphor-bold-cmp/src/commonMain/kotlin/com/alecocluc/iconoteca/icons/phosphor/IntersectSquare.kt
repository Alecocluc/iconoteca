package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.IntersectSquare: ImageVector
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
                moveTo(216f, 84f)
                horizontalLineTo(172f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 40f)
                verticalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(84f)
                verticalLineToRelative(44f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(96f)
                arcTo(12f, 12f, 0f, false, false, 216f, 84f)
                close()
                moveTo(52f, 148f)
                verticalLineTo(52f)
                horizontalLineToRelative(96f)
                verticalLineTo(84f)
                horizontalLineTo(96f)
                arcTo(12f, 12f, 0f, false, false, 84f, 96f)
                verticalLineToRelative(52f)
                close()
                moveToRelative(56f, -23f)
                lineToRelative(23f, 23f)
                horizontalLineTo(108f)
                close()
                moveTo(148f, 131f)
                lineToRelative(-23f, -23f)
                horizontalLineToRelative(23f)
                close()
                moveToRelative(56f, 73f)
                horizontalLineTo(108f)
                verticalLineTo(172f)
                horizontalLineToRelative(52f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(108f)
                horizontalLineToRelative(32f)
                close()
            }
        }.build()
        return _IntersectSquare!!
    }

@Suppress("ObjectPropertyName")
private var _IntersectSquare: ImageVector? = null
