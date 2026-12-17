package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ListChecks: ImageVector
    get() {
        if (_ListChecks != null) {
            return _ListChecks!!
        }
        _ListChecks = ImageVector.Builder(
            name = "ListChecks",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222f, 128f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(128f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(88f)
                arcTo(6f, 6f, 0f, false, true, 222f, 128f)
                close()
                moveTo(128f, 70f)
                horizontalLineToRelative(88f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(128f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveToRelative(88f, 116f)
                horizontalLineTo(128f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(88f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(83.76f, 43.76f)
                lineTo(56f, 71.51f)
                lineTo(44.24f, 59.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                lineToRelative(16f, 16f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, 0f)
                lineToRelative(32f, -32f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                close()
                moveToRelative(0f, 64f)
                lineTo(56f, 135.51f)
                lineTo(44.24f, 123.76f)
                arcToRelative(6f, 6f, 0f, true, false, -8.48f, 8.48f)
                lineToRelative(16f, 16f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, 0f)
                lineToRelative(32f, -32f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                close()
                moveToRelative(0f, 64f)
                lineTo(56f, 199.51f)
                lineTo(44.24f, 187.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                lineToRelative(16f, 16f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, 0f)
                lineToRelative(32f, -32f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                close()
            }
        }.build()
        return _ListChecks!!
    }

@Suppress("ObjectPropertyName")
private var _ListChecks: ImageVector? = null
