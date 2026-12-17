package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Buildings: ImageVector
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
                moveTo(240f, 210f)
                horizontalLineTo(222f)
                verticalLineTo(96f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(142f)
                verticalLineTo(32f)
                arcToRelative(14f, 14f, 0f, false, false, -21.77f, -11.64f)
                lineToRelative(-80f, 53.33f)
                arcTo(14f, 14f, 0f, false, false, 34f, 85.34f)
                verticalLineTo(210f)
                horizontalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(240f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(208f, 94f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(210f)
                horizontalLineTo(142f)
                verticalLineTo(94f)
                close()
                moveTo(46f, 85.34f)
                arcToRelative(2f, 2f, 0f, false, true, 0.89f, -1.66f)
                lineToRelative(80f, -53.34f)
                arcTo(2f, 2f, 0f, false, true, 130f, 32f)
                verticalLineTo(210f)
                horizontalLineTo(46f)
                close()
                moveTo(110f, 112f)
                verticalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(-32f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(0f, 56f)
                verticalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(32f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
            }
        }.build()
        return _Buildings!!
    }

@Suppress("ObjectPropertyName")
private var _Buildings: ImageVector? = null
