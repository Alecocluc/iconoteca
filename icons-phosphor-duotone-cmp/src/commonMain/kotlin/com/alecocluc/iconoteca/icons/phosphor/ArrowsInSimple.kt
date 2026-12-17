package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowsInSimple: ImageVector
    get() {
        if (_ArrowsInSimple != null) {
            return _ArrowsInSimple!!
        }
        _ArrowsInSimple = ImageVector.Builder(
            name = "ArrowsInSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 112f)
                horizontalLineTo(144f)
                verticalLineTo(64f)
                close()
                moveToRelative(-80f, 80f)
                verticalLineTo(144f)
                horizontalLineTo(64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.66f, 42.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineTo(168f, 76.69f)
                lineTo(149.66f, 58.34f)
                arcTo(8f, 8f, 0f, false, false, 136f, 64f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -13.66f)
                lineTo(179.31f, 88f)
                lineToRelative(34.35f, -34.34f)
                arcTo(8f, 8f, 0f, false, false, 213.66f, 42.34f)
                close()
                moveTo(152f, 104f)
                verticalLineTo(83.31f)
                lineTo(172.69f, 104f)
                close()
                moveToRelative(-40f, 32f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineTo(76.69f, 168f)
                lineTo(42.34f, 202.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineTo(88f, 179.31f)
                lineToRelative(18.34f, 18.35f)
                arcTo(8f, 8f, 0f, false, false, 120f, 192f)
                verticalLineTo(144f)
                arcTo(8f, 8f, 0f, false, false, 112f, 136f)
                close()
                moveToRelative(-8f, 36.69f)
                lineTo(83.31f, 152f)
                horizontalLineTo(104f)
                close()
            }
        }.build()
        return _ArrowsInSimple!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsInSimple: ImageVector? = null
