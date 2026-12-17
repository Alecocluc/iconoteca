package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.SplitVertical: ImageVector
    get() {
        if (_SplitVertical != null) {
            return _SplitVertical!!
        }
        _SplitVertical = ImageVector.Builder(
            name = "SplitVertical",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(160f, 56f)
                horizontalLineTo(96f)
                lineToRelative(32f, -32f)
                close()
                moveTo(128f, 232f)
                lineToRelative(32f, -32f)
                horizontalLineTo(96f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 144f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(32f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineToRelative(32f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 160f, 192f)
                horizontalLineTo(136f)
                verticalLineTo(160f)
                horizontalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(-80f, 76.69f)
                lineTo(115.31f, 208f)
                horizontalLineToRelative(25.38f)
                close()
                moveTo(48f, 112f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(136f)
                verticalLineTo(64f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -13.66f)
                lineToRelative(-32f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-32f, 32f)
                arcTo(8f, 8f, 0f, false, false, 96f, 64f)
                horizontalLineToRelative(24f)
                verticalLineTo(96f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(80f, -76.69f)
                lineTo(140.69f, 48f)
                horizontalLineTo(115.31f)
                close()
            }
        }.build()
        return _SplitVertical!!
    }

@Suppress("ObjectPropertyName")
private var _SplitVertical: ImageVector? = null
