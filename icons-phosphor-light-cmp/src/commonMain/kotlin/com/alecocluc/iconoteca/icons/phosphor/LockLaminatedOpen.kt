package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.LockLaminatedOpen: ImageVector
    get() {
        if (_LockLaminatedOpen != null) {
            return _LockLaminatedOpen!!
        }
        _LockLaminatedOpen = ImageVector.Builder(
            name = "LockLaminatedOpen",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 82f)
                horizontalLineTo(94f)
                verticalLineTo(56f)
                arcToRelative(34f, 34f, 0f, false, true, 34f, -34f)
                curveToRelative(16.3f, 0f, 31f, 11.69f, 34.12f, 27.19f)
                arcToRelative(6f, 6f, 0f, false, false, 11.76f, -2.38f)
                curveTo(169.55f, 25.48f, 150.26f, 10f, 128f, 10f)
                arcTo(46.06f, 46.06f, 0f, false, false, 82f, 56f)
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
                moveToRelative(2f, -64f)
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
        return _LockLaminatedOpen!!
    }

@Suppress("ObjectPropertyName")
private var _LockLaminatedOpen: ImageVector? = null
