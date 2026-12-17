package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowsOutLineHorizontal: ImageVector
    get() {
        if (_ArrowsOutLineHorizontal != null) {
            return _ArrowsOutLineHorizontal!!
        }
        _ArrowsOutLineHorizontal = ImageVector.Builder(
            name = "ArrowsOutLineHorizontal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(16f, 128f)
                lineTo(48f, 96f)
                verticalLineToRelative(64f)
                close()
                moveTo(208f, 96f)
                verticalLineToRelative(64f)
                lineToRelative(32f, -32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136f, 40f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(-32f, 88f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(56f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, -13.66f, 5.66f)
                lineToRelative(-32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, false, true, 56f, 96f)
                verticalLineToRelative(24f)
                horizontalLineTo(96f)
                arcTo(8f, 8f, 0f, false, true, 104f, 128f)
                close()
                moveTo(40f, 115.31f)
                lineTo(27.31f, 128f)
                lineTo(40f, 140.69f)
                close()
                moveToRelative(205.66f, 18.35f)
                lineToRelative(-32f, 32f)
                arcTo(8f, 8f, 0f, false, true, 200f, 160f)
                verticalLineTo(136f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(40f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 13.66f, -5.66f)
                lineToRelative(32f, 32f)
                arcTo(8f, 8f, 0f, false, true, 245.66f, 133.66f)
                close()
                moveToRelative(-17f, -5.66f)
                lineTo(216f, 115.31f)
                verticalLineToRelative(25.38f)
                close()
            }
        }.build()
        return _ArrowsOutLineHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsOutLineHorizontal: ImageVector? = null
