package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ChartScatter: ImageVector
    get() {
        if (_ChartScatter != null) {
            return _ChartScatter!!
        }
        _ChartScatter = ImageVector.Builder(
            name = "ChartScatter",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 208f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(196f)
                horizontalLineTo(224f)
                arcTo(12f, 12f, 0f, false, true, 236f, 208f)
                close()
                moveTo(116f, 148f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, -16f)
                arcTo(16f, 16f, 0f, false, false, 116f, 148f)
                close()
                moveToRelative(-8f, -40f)
                arcTo(16f, 16f, 0f, true, false, 92f, 92f)
                arcTo(16f, 16f, 0f, false, false, 108f, 108f)
                close()
                moveTo(76f, 180f)
                arcToRelative(16f, 16f, 0f, true, false, -16f, -16f)
                arcTo(16f, 16f, 0f, false, false, 76f, 180f)
                close()
                moveToRelative(96f, -48f)
                arcToRelative(16f, 16f, 0f, true, false, -16f, -16f)
                arcTo(16f, 16f, 0f, false, false, 172f, 132f)
                close()
                moveToRelative(24f, -40f)
                arcToRelative(16f, 16f, 0f, true, false, -16f, -16f)
                arcTo(16f, 16f, 0f, false, false, 196f, 92f)
                close()
                moveToRelative(-24f, 72f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, -16f)
                arcTo(16f, 16f, 0f, false, false, 172f, 164f)
                close()
            }
        }.build()
        return _ChartScatter!!
    }

@Suppress("ObjectPropertyName")
private var _ChartScatter: ImageVector? = null
