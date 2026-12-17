package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.DiceFour: ImageVector
    get() {
        if (_DiceFour != null) {
            return _DiceFour!!
        }
        _DiceFour = ImageVector.Builder(
            name = "DiceFour",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 64f)
                verticalLineTo(192f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, 24f)
                horizontalLineTo(64f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, -24f)
                verticalLineTo(64f)
                arcTo(24f, 24f, 0f, false, true, 64f, 40f)
                horizontalLineTo(192f)
                arcTo(24f, 24f, 0f, false, true, 216f, 64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 32f)
                horizontalLineTo(64f)
                arcTo(32f, 32f, 0f, false, false, 32f, 64f)
                verticalLineTo(192f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, 32f)
                horizontalLineTo(192f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, -32f)
                verticalLineTo(64f)
                arcTo(32f, 32f, 0f, false, false, 192f, 32f)
                close()
                moveToRelative(16f, 160f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(64f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, true, 64f, 48f)
                horizontalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                close()
                moveToRelative(-96f, -92f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 112f, 100f)
                close()
                moveToRelative(56f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 168f, 100f)
                close()
                moveToRelative(-56f, 56f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 112f, 156f)
                close()
                moveToRelative(56f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 168f, 156f)
                close()
            }
        }.build()
        return _DiceFour!!
    }

@Suppress("ObjectPropertyName")
private var _DiceFour: ImageVector? = null
