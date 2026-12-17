package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowsSplit: ImageVector
    get() {
        if (_ArrowsSplit != null) {
            return _ArrowsSplit!!
        }
        _ArrowsSplit = ImageVector.Builder(
            name = "ArrowsSplit",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(32f, 184f)
                horizontalLineTo(96f)
                lineTo(64f, 216f)
                close()
                moveToRelative(128f, 0f)
                lineToRelative(32f, 32f)
                lineToRelative(32f, -32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(231.39f, 180.94f)
                arcTo(8f, 8f, 0f, false, false, 224f, 176f)
                horizontalLineTo(200f)
                verticalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, false, -2.34f, -5.66f)
                lineTo(136f, 68.69f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(68.69f)
                lineTo(58.34f, 130.34f)
                arcTo(8f, 8f, 0f, false, false, 56f, 136f)
                verticalLineToRelative(40f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineToRelative(32f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 96f, 176f)
                horizontalLineTo(72f)
                verticalLineTo(139.31f)
                lineToRelative(56f, -56f)
                lineToRelative(56f, 56f)
                verticalLineTo(176f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineToRelative(32f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 231.39f, 180.94f)
                close()
                moveTo(64f, 204.69f)
                lineTo(51.31f, 192f)
                horizontalLineTo(76.69f)
                close()
                moveToRelative(128f, 0f)
                lineTo(179.31f, 192f)
                horizontalLineToRelative(25.38f)
                close()
            }
        }.build()
        return _ArrowsSplit!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsSplit: ImageVector? = null
