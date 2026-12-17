package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Chalkboard: ImageVector
    get() {
        if (_Chalkboard != null) {
            return _Chalkboard!!
        }
        _Chalkboard = ImageVector.Builder(
            name = "Chalkboard",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 196f)
                horizontalLineTo(228f)
                verticalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 56f)
                verticalLineTo(196f)
                horizontalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(240f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(36f, 56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(196f)
                horizontalLineTo(196f)
                verticalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(120f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(28f)
                horizontalLineTo(68f)
                verticalLineTo(84f)
                horizontalLineTo(188f)
                verticalLineToRelative(52f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(196f)
                horizontalLineTo(36f)
                close()
                moveTo(188f, 196f)
                horizontalLineTo(124f)
                verticalLineTo(172f)
                horizontalLineToRelative(64f)
                close()
            }
        }.build()
        return _Chalkboard!!
    }

@Suppress("ObjectPropertyName")
private var _Chalkboard: ImageVector? = null
