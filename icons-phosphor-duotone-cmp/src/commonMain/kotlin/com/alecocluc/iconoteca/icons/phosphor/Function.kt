package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Function: ImageVector
    get() {
        if (_Function != null) {
            return _Function!!
        }
        _Function = ImageVector.Builder(
            name = "Function",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(184f, 48f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(96f)
                arcTo(8f, 8f, 0f, false, true, 184f, 48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(170.71f)
                arcToRelative(24f, 24f, 0f, false, false, -23.62f, 19.71f)
                lineTo(137.59f, 120f)
                horizontalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(134.68f)
                lineToRelative(-10f, 55.16f)
                arcTo(40f, 40f, 0f, false, true, 85.29f, 224f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(85.29f)
                arcToRelative(24f, 24f, 0f, false, false, 23.62f, -19.71f)
                lineToRelative(9.5f, -52.29f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(49.32f)
                lineToRelative(10f, -55.16f)
                arcTo(40f, 40f, 0f, false, true, 170.71f, 32f)
                horizontalLineTo(200f)
                arcTo(8f, 8f, 0f, false, true, 208f, 40f)
                close()
            }
        }.build()
        return _Function!!
    }

@Suppress("ObjectPropertyName")
private var _Function: ImageVector? = null
