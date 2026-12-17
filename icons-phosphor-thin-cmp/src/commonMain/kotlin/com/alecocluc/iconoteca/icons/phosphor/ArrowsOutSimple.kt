package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowsOutSimple: ImageVector
    get() {
        if (_ArrowsOutSimple != null) {
            return _ArrowsOutSimple!!
        }
        _ArrowsOutSimple = ImageVector.Builder(
            name = "ArrowsOutSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 48f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(57.66f)
                lineToRelative(-57.17f, 57.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineTo(198.34f, 52f)
                horizontalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(48f)
                arcTo(4f, 4f, 0f, false, true, 212f, 48f)
                close()
                moveTo(109.17f, 141.17f)
                lineTo(52f, 198.34f)
                verticalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(57.66f)
                lineToRelative(57.17f, -57.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, -5.66f)
                close()
            }
        }.build()
        return _ArrowsOutSimple!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsOutSimple: ImageVector? = null
