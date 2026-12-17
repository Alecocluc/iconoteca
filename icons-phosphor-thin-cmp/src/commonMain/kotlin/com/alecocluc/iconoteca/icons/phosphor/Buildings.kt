package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Buildings: ImageVector
    get() {
        if (_Buildings != null) {
            return _Buildings!!
        }
        _Buildings = ImageVector.Builder(
            name = "Buildings",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 212f)
                horizontalLineTo(220f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(140f)
                verticalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, -18.66f, -10f)
                lineToRelative(-80f, 53.33f)
                arcToRelative(12f, 12f, 0f, false, false, -5.34f, 10f)
                verticalLineTo(212f)
                horizontalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(240f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(208f, 92f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(212f)
                horizontalLineTo(140f)
                verticalLineTo(92f)
                close()
                moveTo(44f, 85.34f)
                arcTo(4f, 4f, 0f, false, true, 45.78f, 82f)
                lineToRelative(80f, -53.33f)
                arcTo(4f, 4f, 0f, false, true, 132f, 32f)
                verticalLineTo(212f)
                horizontalLineTo(44f)
                close()
                moveTo(108f, 112f)
                verticalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(-32f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(0f, 56f)
                verticalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(32f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _Buildings!!
    }

@Suppress("ObjectPropertyName")
private var _Buildings: ImageVector? = null
