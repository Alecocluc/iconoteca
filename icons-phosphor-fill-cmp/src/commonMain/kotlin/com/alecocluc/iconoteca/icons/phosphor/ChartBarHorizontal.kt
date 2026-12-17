package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ChartBarHorizontal: ImageVector
    get() {
        if (_ChartBarHorizontal != null) {
            return _ChartBarHorizontal!!
        }
        _ChartBarHorizontal = ImageVector.Builder(
            name = "ChartBarHorizontal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 112f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(8f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                verticalLineToRelative(16f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 112f)
                close()
            }
        }.build()
        return _ChartBarHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _ChartBarHorizontal: ImageVector? = null
