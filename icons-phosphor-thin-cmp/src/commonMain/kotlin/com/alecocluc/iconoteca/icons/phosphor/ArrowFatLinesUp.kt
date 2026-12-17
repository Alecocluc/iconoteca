package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowFatLinesUp: ImageVector
    get() {
        if (_ArrowFatLinesUp != null) {
            return _ArrowFatLinesUp!!
        }
        _ArrowFatLinesUp = ImageVector.Builder(
            name = "ArrowFatLinesUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(226.83f, 117.17f)
                lineToRelative(-96f, -96f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 0f)
                lineToRelative(-96f, 96f)
                arcTo(4f, 4f, 0f, false, false, 32f, 124f)
                horizontalLineTo(76f)
                verticalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(124f)
                horizontalLineToRelative(44f)
                arcToRelative(4f, 4f, 0f, false, false, 2.83f, -6.83f)
                close()
                moveTo(176f, 116f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(28f)
                horizontalLineTo(84f)
                verticalLineTo(120f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(41.66f)
                lineTo(128f, 29.66f)
                lineTo(214.34f, 116f)
                close()
                moveToRelative(4f, 100f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(96f)
                arcTo(4f, 4f, 0f, false, true, 180f, 216f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(96f)
                arcTo(4f, 4f, 0f, false, true, 180f, 184f)
                close()
            }
        }.build()
        return _ArrowFatLinesUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatLinesUp: ImageVector? = null
