package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowFatLinesLeft: ImageVector
    get() {
        if (_ArrowFatLinesLeft != null) {
            return _ArrowFatLinesLeft!!
        }
        _ArrowFatLinesLeft = ImageVector.Builder(
            name = "ArrowFatLinesLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152f, 76f)
                horizontalLineTo(124f)
                verticalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, -6.83f, -2.83f)
                lineToRelative(-96f, 96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 5.66f)
                lineToRelative(96f, 96f)
                arcTo(4f, 4f, 0f, false, false, 124f, 224f)
                verticalLineTo(180f)
                horizontalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(80f)
                arcTo(4f, 4f, 0f, false, false, 152f, 76f)
                close()
                moveToRelative(-4f, 96f)
                horizontalLineTo(120f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(38.34f)
                lineTo(29.66f, 128f)
                lineTo(116f, 41.66f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(28f)
                close()
                moveToRelative(72f, -92f)
                verticalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(-32f, 0f)
                verticalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _ArrowFatLinesLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatLinesLeft: ImageVector? = null
