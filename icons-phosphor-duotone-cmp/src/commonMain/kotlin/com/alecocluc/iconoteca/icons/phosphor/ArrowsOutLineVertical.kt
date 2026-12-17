package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowsOutLineVertical: ImageVector
    get() {
        if (_ArrowsOutLineVertical != null) {
            return _ArrowsOutLineVertical!!
        }
        _ArrowsOutLineVertical = ImageVector.Builder(
            name = "ArrowsOutLineVertical",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(160f, 48f)
                horizontalLineTo(96f)
                lineToRelative(32f, -32f)
                close()
                moveTo(128f, 240f)
                lineToRelative(32f, -32f)
                horizontalLineTo(96f)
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
                moveTo(88.61f, 51.06f)
                arcToRelative(8f, 8f, 0f, false, true, 1.73f, -8.72f)
                lineToRelative(32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(32f, 32f)
                arcTo(8f, 8f, 0f, false, true, 160f, 56f)
                horizontalLineTo(136f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(56f)
                horizontalLineTo(96f)
                arcTo(8f, 8f, 0f, false, true, 88.61f, 51.06f)
                close()
                moveTo(115.31f, 40f)
                horizontalLineToRelative(25.38f)
                lineTo(128f, 27.31f)
                close()
                moveToRelative(52.08f, 164.94f)
                arcToRelative(8f, 8f, 0f, false, true, -1.73f, 8.72f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-32f, -32f)
                arcTo(8f, 8f, 0f, false, true, 96f, 200f)
                horizontalLineToRelative(24f)
                verticalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(40f)
                horizontalLineToRelative(24f)
                arcTo(8f, 8f, 0f, false, true, 167.39f, 204.94f)
                close()
                moveTo(140.69f, 216f)
                horizontalLineTo(115.31f)
                lineTo(128f, 228.69f)
                close()
            }
        }.build()
        return _ArrowsOutLineVertical!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsOutLineVertical: ImageVector? = null
