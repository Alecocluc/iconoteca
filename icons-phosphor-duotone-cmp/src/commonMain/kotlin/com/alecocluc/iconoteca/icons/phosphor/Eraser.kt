package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Eraser: ImageVector
    get() {
        if (_Eraser != null) {
            return _Eraser!!
        }
        _Eraser = ImageVector.Builder(
            name = "Eraser",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(160f, 168f)
                lineToRelative(-48f, 48f)
                horizontalLineTo(66.75f)
                lineTo(36.69f, 185.94f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, -22.63f)
                lineTo(96f, 104f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(225f, 80.4f)
                lineTo(183.6f, 39f)
                arcToRelative(24f, 24f, 0f, false, false, -33.94f, 0f)
                lineTo(31f, 157.66f)
                arcToRelative(24f, 24f, 0f, false, false, 0f, 33.94f)
                lineToRelative(30.06f, 30.06f)
                arcTo(8f, 8f, 0f, false, false, 66.74f, 224f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineToRelative(-84.7f)
                lineTo(225f, 114.34f)
                arcTo(24f, 24f, 0f, false, false, 225f, 80.4f)
                close()
                moveTo(108.68f, 208f)
                horizontalLineTo(70.05f)
                lineTo(42.33f, 180.28f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.31f)
                lineTo(96f, 115.31f)
                lineTo(148.69f, 168f)
                close()
                moveToRelative(105f, -105f)
                lineTo(160f, 156.69f)
                lineTo(107.31f, 104f)
                lineTo(161f, 50.34f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(41.38f, 41.38f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.31f)
                close()
            }
        }.build()
        return _Eraser!!
    }

@Suppress("ObjectPropertyName")
private var _Eraser: ImageVector? = null
