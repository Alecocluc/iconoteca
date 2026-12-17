package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowsInLineVertical: ImageVector
    get() {
        if (_ArrowsInLineVertical != null) {
            return _ArrowsInLineVertical!!
        }
        _ArrowsInLineVertical = ImageVector.Builder(
            name = "ArrowsInLineVertical",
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
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 128f)
                close()
                moveTo(90.34f, 69.66f)
                arcTo(8f, 8f, 0f, false, true, 96f, 56f)
                horizontalLineToRelative(24f)
                verticalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(56f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, 5.66f, 13.66f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                close()
                moveToRelative(25f, 2.34f)
                lineTo(128f, 84.69f)
                lineTo(140.69f, 72f)
                close()
                moveToRelative(50.35f, 114.34f)
                arcTo(8f, 8f, 0f, false, true, 160f, 200f)
                horizontalLineTo(136f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(200f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, -5.66f, -13.66f)
                lineToRelative(32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                close()
                moveToRelative(-25f, -2.34f)
                lineTo(128f, 171.31f)
                lineTo(115.31f, 184f)
                close()
            }
        }.build()
        return _ArrowsInLineVertical!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsInLineVertical: ImageVector? = null
