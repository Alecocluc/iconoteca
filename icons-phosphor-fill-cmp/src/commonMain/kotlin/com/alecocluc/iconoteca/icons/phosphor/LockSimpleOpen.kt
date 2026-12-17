package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.LockSimpleOpen: ImageVector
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
                moveTo(224f, 96f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(96f)
                arcTo(16f, 16f, 0f, false, true, 48f, 80f)
                horizontalLineTo(80f)
                verticalLineTo(56f)
                arcTo(48.05f, 48.05f, 0f, false, true, 128f, 8f)
                curveToRelative(23.2f, 0f, 43.32f, 16.15f, 47.84f, 38.41f)
                arcToRelative(8f, 8f, 0f, false, true, -15.68f, 3.18f)
                curveTo(157.2f, 35f, 143.37f, 24f, 128f, 24f)
                arcTo(32f, 32f, 0f, false, false, 96f, 56f)
                verticalLineTo(80f)
                horizontalLineTo(208f)
                arcTo(16f, 16f, 0f, false, true, 224f, 96f)
                close()
            }
        }.build()
        return _LockSimpleOpen!!
    }

@Suppress("ObjectPropertyName")
private var _LockSimpleOpen: ImageVector? = null
