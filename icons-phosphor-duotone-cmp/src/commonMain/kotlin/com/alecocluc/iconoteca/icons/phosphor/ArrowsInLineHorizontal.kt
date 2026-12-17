package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowsInLineHorizontal: ImageVector
    get() {
        if (_ArrowsInLineHorizontal != null) {
            return _ArrowsInLineHorizontal!!
        }
        _ArrowsInLineHorizontal = ImageVector.Builder(
            name = "ArrowsInLineHorizontal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(64f, 96f)
                lineToRelative(32f, 32f)
                lineTo(64f, 160f)
                close()
                moveToRelative(96f, 32f)
                lineToRelative(32f, 32f)
                verticalLineTo(96f)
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
                moveToRelative(-34.34f, 82.34f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.32f)
                lineToRelative(-32f, 32f)
                arcTo(8f, 8f, 0f, false, true, 56f, 160f)
                verticalLineTo(136f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(56f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 13.66f, -5.66f)
                close()
                moveToRelative(-17f, 5.66f)
                lineTo(72f, 115.31f)
                verticalLineToRelative(25.38f)
                close()
                moveTo(248f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(200f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, -13.66f, 5.66f)
                lineToRelative(-32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, false, true, 200f, 96f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(40f)
                arcTo(8f, 8f, 0f, false, true, 248f, 128f)
                close()
                moveToRelative(-64f, -12.69f)
                lineTo(171.31f, 128f)
                lineTo(184f, 140.69f)
                close()
            }
        }.build()
        return _ArrowsInLineHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsInLineHorizontal: ImageVector? = null
