package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowsOutCardinal: ImageVector
    get() {
        if (_ArrowsOutCardinal != null) {
            return _ArrowsOutCardinal!!
        }
        _ArrowsOutCardinal = ImageVector.Builder(
            name = "ArrowsOutCardinal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 24f)
                lineToRelative(32f, 32f)
                horizontalLineTo(96f)
                close()
                moveToRelative(0f, 208f)
                lineToRelative(32f, -32f)
                horizontalLineTo(96f)
                close()
                moveTo(200f, 96f)
                verticalLineToRelative(64f)
                lineToRelative(32f, -32f)
                close()
                moveTo(24f, 128f)
                lineToRelative(32f, 32f)
                verticalLineTo(96f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 64f)
                horizontalLineToRelative(24f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(64f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -13.66f)
                lineToRelative(-32f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-32f, 32f)
                arcTo(8f, 8f, 0f, false, false, 96f, 64f)
                close()
                moveToRelative(32f, -28.69f)
                lineTo(140.69f, 48f)
                horizontalLineTo(115.31f)
                close()
                moveTo(160f, 192f)
                horizontalLineTo(136f)
                verticalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(32f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineToRelative(32f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 160f, 192f)
                close()
                moveToRelative(-32f, 28.69f)
                lineTo(115.31f, 208f)
                horizontalLineToRelative(25.38f)
                close()
                moveToRelative(109.66f, -98.35f)
                lineToRelative(-32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 192f, 96f)
                verticalLineToRelative(24f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 13.66f, 5.66f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 237.66f, 122.34f)
                close()
                moveTo(208f, 140.69f)
                verticalLineTo(115.31f)
                lineTo(220.69f, 128f)
                close()
                moveTo(96f, 136f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(64f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, -13.66f, -5.66f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.32f)
                lineToRelative(32f, 32f)
                arcTo(8f, 8f, 0f, false, false, 64f, 160f)
                verticalLineTo(136f)
                close()
                moveToRelative(-48f, 4.69f)
                lineTo(35.31f, 128f)
                lineTo(48f, 115.31f)
                close()
            }
        }.build()
        return _ArrowsOutCardinal!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsOutCardinal: ImageVector? = null
