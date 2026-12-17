package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Note: ImageVector
    get() {
        if (_Note != null) {
            return _Note!!
        }
        _Note = ImageVector.Builder(
            name = "Note",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(92f, 96f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(96f)
                arcTo(4f, 4f, 0f, false, true, 92f, 96f)
                close()
                moveToRelative(4f, 36f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveToRelative(32f, 24f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(220f, 48f)
                verticalLineTo(156.69f)
                arcToRelative(11.9f, 11.9f, 0f, false, true, -3.52f, 8.48f)
                lineToRelative(-51.31f, 51.32f)
                arcToRelative(11.93f, 11.93f, 0f, false, true, -8.48f, 3.51f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, true, 48f, 36f)
                horizontalLineTo(208f)
                arcTo(12f, 12f, 0f, false, true, 220f, 48f)
                close()
                moveTo(48f, 212f)
                horizontalLineTo(156f)
                verticalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(52f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(208f)
                arcTo(4f, 4f, 0f, false, false, 48f, 212f)
                close()
                moveToRelative(158.35f, -48f)
                horizontalLineTo(164f)
                verticalLineToRelative(42.35f)
                close()
            }
        }.build()
        return _Note!!
    }

@Suppress("ObjectPropertyName")
private var _Note: ImageVector? = null
