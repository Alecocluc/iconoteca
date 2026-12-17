package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Note: ImageVector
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
                moveTo(84f, 108f)
                arcTo(12f, 12f, 0f, false, true, 96f, 96f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(96f)
                arcTo(12f, 12f, 0f, false, true, 84f, 108f)
                close()
                moveToRelative(32f, 28f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(228f, 48f)
                verticalLineTo(156.69f)
                arcToRelative(19.86f, 19.86f, 0f, false, true, -5.86f, 14.14f)
                lineToRelative(-51.31f, 51.31f)
                arcTo(19.86f, 19.86f, 0f, false, true, 156.69f, 228f)
                horizontalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, true, 48f, 28f)
                horizontalLineTo(208f)
                arcTo(20f, 20f, 0f, false, true, 228f, 48f)
                close()
                moveTo(52f, 204f)
                horizontalLineToRelative(92f)
                verticalLineTo(156f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(48f)
                verticalLineTo(52f)
                horizontalLineTo(52f)
                close()
                moveToRelative(139f, -36f)
                horizontalLineTo(168f)
                verticalLineToRelative(23f)
                close()
            }
        }.build()
        return _Note!!
    }

@Suppress("ObjectPropertyName")
private var _Note: ImageVector? = null
