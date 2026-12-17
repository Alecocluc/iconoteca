package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowsOutCardinal: ImageVector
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
            ) {
                moveTo(90.34f, 61.66f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineToRelative(32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(32f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(136f, 43.31f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(43.31f)
                lineTo(101.66f, 61.66f)
                arcTo(8f, 8f, 0f, false, true, 90.34f, 61.66f)
                close()
                moveToRelative(64f, 132.68f)
                lineTo(136f, 212.69f)
                verticalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(52.69f)
                lineToRelative(-18.34f, -18.35f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineToRelative(32f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(32f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                close()
                moveToRelative(83.32f, -72f)
                lineToRelative(-32f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineTo(212.69f, 120f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(52.69f)
                lineToRelative(-18.35f, 18.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 237.66f, 122.34f)
                close()
                moveTo(43.31f, 136f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(43.31f)
                lineToRelative(18.35f, -18.34f)
                arcTo(8f, 8f, 0f, false, false, 50.34f, 90.34f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.32f)
                lineToRelative(32f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                close()
            }
        }.build()
        return _ArrowsOutCardinal!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsOutCardinal: ImageVector? = null
