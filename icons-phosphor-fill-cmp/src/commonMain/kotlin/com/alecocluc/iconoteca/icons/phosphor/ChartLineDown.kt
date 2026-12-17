package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ChartLineDown: ImageVector
    get() {
        if (_ChartLineDown != null) {
            return _ChartLineDown!!
        }
        _ChartLineDown = ImageVector.Builder(
            name = "ChartLineDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(60.69f)
                lineToRelative(56f, 56f)
                lineToRelative(26.34f, -26.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineTo(180f, 136.69f)
                lineToRelative(14.34f, -14.35f)
                arcTo(8f, 8f, 0f, false, true, 208f, 128f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, true, -5.66f, -13.66f)
                lineTo(168.69f, 148f)
                lineTo(128f, 107.31f)
                lineToRelative(-26.34f, 26.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineTo(40f, 83.31f)
                verticalLineTo(200f)
                horizontalLineTo(224f)
                arcTo(8f, 8f, 0f, false, true, 232f, 208f)
                close()
            }
        }.build()
        return _ChartLineDown!!
    }

@Suppress("ObjectPropertyName")
private var _ChartLineDown: ImageVector? = null
