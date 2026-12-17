package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowsOut: ImageVector
    get() {
        if (_ArrowsOut != null) {
            return _ArrowsOut!!
        }
        _ArrowsOut = ImageVector.Builder(
            name = "ArrowsOut",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 48f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(67.31f)
                lineToRelative(-42.34f, 42.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(188.69f, 56f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(48f)
                arcTo(8f, 8f, 0f, false, true, 216f, 48f)
                close()
                moveTo(98.34f, 146.34f)
                lineTo(56f, 188.69f)
                verticalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(67.31f)
                lineToRelative(42.35f, -42.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                close()
                moveTo(208f, 152f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(28.69f)
                lineToRelative(-42.34f, -42.35f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineTo(188.69f, 200f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(160f)
                arcTo(8f, 8f, 0f, false, false, 208f, 152f)
                close()
                moveTo(67.31f, 56f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(67.31f)
                lineToRelative(42.34f, 42.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                close()
            }
        }.build()
        return _ArrowsOut!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsOut: ImageVector? = null
