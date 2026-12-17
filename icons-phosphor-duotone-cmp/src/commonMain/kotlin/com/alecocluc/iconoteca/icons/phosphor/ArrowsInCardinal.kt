package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowsInCardinal: ImageVector
    get() {
        if (_ArrowsInCardinal != null) {
            return _ArrowsInCardinal!!
        }
        _ArrowsInCardinal = ImageVector.Builder(
            name = "ArrowsInCardinal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 96f)
                lineTo(96f, 64f)
                horizontalLineToRelative(64f)
                close()
                moveTo(96f, 192f)
                horizontalLineToRelative(64f)
                lineToRelative(-32f, -32f)
                close()
                moveToRelative(64f, -64f)
                lineToRelative(32f, 32f)
                verticalLineTo(96f)
                close()
                moveTo(64f, 96f)
                verticalLineToRelative(64f)
                lineToRelative(32f, -32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(122.34f, 101.66f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 160f, 56f)
                horizontalLineTo(136f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(56f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                close()
                moveTo(140.69f, 72f)
                lineTo(128f, 84.69f)
                lineTo(115.31f, 72f)
                close()
                moveToRelative(-7f, 82.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-32f, 32f)
                arcTo(8f, 8f, 0f, false, false, 96f, 200f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(200f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -13.66f)
                close()
                moveTo(115.31f, 184f)
                lineTo(128f, 171.31f)
                lineTo(140.69f, 184f)
                close()
                moveTo(232f, 120f)
                horizontalLineTo(200f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, -13.66f, -5.66f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.32f)
                lineToRelative(32f, 32f)
                arcTo(8f, 8f, 0f, false, false, 200f, 160f)
                verticalLineTo(136f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(-48f, 20.69f)
                lineTo(171.31f, 128f)
                lineTo(184f, 115.31f)
                close()
                moveToRelative(-82.34f, -18.35f)
                lineToRelative(-32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 56f, 96f)
                verticalLineToRelative(24f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(56f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 13.66f, 5.66f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 101.66f, 122.34f)
                close()
                moveTo(72f, 140.69f)
                verticalLineTo(115.31f)
                lineTo(84.69f, 128f)
                close()
            }
        }.build()
        return _ArrowsInCardinal!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsInCardinal: ImageVector? = null
