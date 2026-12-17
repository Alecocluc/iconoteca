package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowLineDown: ImageVector
    get() {
        if (_ArrowLineDown != null) {
            return _ArrowLineDown!!
        }
        _ArrowLineDown = ImageVector.Builder(
            name = "ArrowLineDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 112f)
                lineToRelative(-72f, 72f)
                lineTo(56f, 112f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(122.34f, 189.66f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(72f, -72f)
                arcTo(8f, 8f, 0f, false, false, 200f, 104f)
                horizontalLineTo(136f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(72f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                close()
                moveTo(180.69f, 120f)
                lineTo(128f, 172.69f)
                lineTo(75.31f, 120f)
                close()
                moveTo(224f, 216f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 216f)
                close()
            }
        }.build()
        return _ArrowLineDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineDown: ImageVector? = null
