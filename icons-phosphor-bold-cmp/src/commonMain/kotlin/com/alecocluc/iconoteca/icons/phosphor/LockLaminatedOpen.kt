package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.LockLaminatedOpen: ImageVector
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
                moveTo(208f, 76f)
                horizontalLineTo(100f)
                verticalLineTo(56f)
                arcToRelative(28f, 28f, 0f, false, true, 28f, -28f)
                curveToRelative(13.51f, 0f, 25.65f, 9.62f, 28.24f, 22.39f)
                arcToRelative(12f, 12f, 0f, true, false, 23.52f, -4.78f)
                curveTo(174.87f, 21.5f, 153.1f, 4f, 128f, 4f)
                arcTo(52.06f, 52.06f, 0f, false, false, 76f, 56f)
                verticalLineTo(76f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 96f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(96f)
                arcTo(20f, 20f, 0f, false, false, 208f, 76f)
                close()
                moveTo(52f, 144f)
                horizontalLineTo(204f)
                verticalLineToRelative(16f)
                horizontalLineTo(52f)
                close()
                moveToRelative(152f, -44f)
                verticalLineToRelative(20f)
                horizontalLineTo(52f)
                verticalLineTo(100f)
                close()
                moveTo(52f, 204f)
                verticalLineTo(184f)
                horizontalLineTo(204f)
                verticalLineToRelative(20f)
                close()
            }
        }.build()
        return _LockLaminatedOpen!!
    }

@Suppress("ObjectPropertyName")
private var _LockLaminatedOpen: ImageVector? = null
