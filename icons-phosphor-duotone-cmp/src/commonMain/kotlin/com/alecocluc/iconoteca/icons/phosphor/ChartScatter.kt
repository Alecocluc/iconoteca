package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ChartScatter: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 56f)
                verticalLineTo(208f)
                horizontalLineTo(32f)
                verticalLineTo(48f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(200f)
                horizontalLineTo(224f)
                arcTo(8f, 8f, 0f, false, true, 232f, 208f)
                close()
                moveTo(132f, 160f)
                arcToRelative(12f, 12f, 0f, true, false, -12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 132f, 160f)
                close()
                moveToRelative(-24f, -56f)
                arcTo(12f, 12f, 0f, true, false, 96f, 92f)
                arcTo(12f, 12f, 0f, false, false, 108f, 104f)
                close()
                moveTo(76f, 176f)
                arcToRelative(12f, 12f, 0f, true, false, -12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 76f, 176f)
                close()
                moveToRelative(96f, -48f)
                arcToRelative(12f, 12f, 0f, true, false, -12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 172f, 128f)
                close()
                moveToRelative(24f, -40f)
                arcToRelative(12f, 12f, 0f, true, false, -12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 196f, 88f)
                close()
                moveToRelative(-20f, 76f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 176f, 164f)
                close()
            }
        }.build()
        return _ChartScatter!!
    }

@Suppress("ObjectPropertyName")
private var _ChartScatter: ImageVector? = null
