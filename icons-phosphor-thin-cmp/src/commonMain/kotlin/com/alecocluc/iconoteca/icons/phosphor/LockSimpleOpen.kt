package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.LockSimpleOpen: ImageVector
    get() {
        if (_LockSimpleOpen != null) {
            return _LockSimpleOpen!!
        }
        _LockSimpleOpen = ImageVector.Builder(
            name = "LockSimpleOpen",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 84f)
                horizontalLineTo(92f)
                verticalLineTo(56f)
                arcToRelative(36f, 36f, 0f, false, true, 36f, -36f)
                curveToRelative(17.24f, 0f, 32.75f, 12.38f, 36.08f, 28.8f)
                arcToRelative(4f, 4f, 0f, true, false, 7.84f, -1.6f)
                curveTo(167.78f, 26.81f, 149.31f, 12f, 128f, 12f)
                arcTo(44.05f, 44.05f, 0f, false, false, 84f, 56f)
                verticalLineTo(84f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 96f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(96f)
                arcTo(12f, 12f, 0f, false, false, 208f, 84f)
                close()
                moveToRelative(4f, 124f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _LockSimpleOpen!!
    }

@Suppress("ObjectPropertyName")
private var _LockSimpleOpen: ImageVector? = null
