package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.LockLaminated: ImageVector
    get() {
        if (_LockLaminated != null) {
            return _LockLaminated!!
        }
        _LockLaminated = ImageVector.Builder(
            name = "LockLaminated",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 82f)
                horizontalLineTo(174f)
                verticalLineTo(56f)
                arcToRelative(46f, 46f, 0f, false, false, -92f, 0f)
                verticalLineTo(82f)
                horizontalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 34f, 96f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(96f)
                arcTo(14f, 14f, 0f, false, false, 208f, 82f)
                close()
                moveTo(46f, 126f)
                horizontalLineTo(210f)
                verticalLineToRelative(20f)
                horizontalLineTo(46f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(210f)
                verticalLineToRelative(20f)
                horizontalLineTo(46f)
                close()
                moveTo(94f, 56f)
                arcToRelative(34f, 34f, 0f, false, true, 68f, 0f)
                verticalLineTo(82f)
                horizontalLineTo(94f)
                close()
                moveTo(48f, 94f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(18f)
                horizontalLineTo(46f)
                verticalLineTo(96f)
                arcTo(2f, 2f, 0f, false, true, 48f, 94f)
                close()
                moveTo(208f, 210f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(190f)
                horizontalLineTo(210f)
                verticalLineToRelative(18f)
                arcTo(2f, 2f, 0f, false, true, 208f, 210f)
                close()
            }
        }.build()
        return _LockLaminated!!
    }

@Suppress("ObjectPropertyName")
private var _LockLaminated: ImageVector? = null
