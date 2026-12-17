package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TextOutdent: ImageVector
    get() {
        if (_TextOutdent != null) {
            return _TextOutdent!!
        }
        _TextOutdent = ImageVector.Builder(
            name = "TextOutdent",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(72f, 56f)
                verticalLineToRelative(80f)
                lineTo(32f, 96f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 128f)
                close()
                moveTo(112f, 72f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveTo(216f, 184f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(66.34f, 141.66f)
                lineToRelative(-40f, -40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineToRelative(40f, -40f)
                arcTo(8f, 8f, 0f, false, true, 80f, 56f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, true, -13.66f, 5.66f)
                close()
                moveTo(64f, 75.31f)
                lineTo(43.31f, 96f)
                lineTo(64f, 116.69f)
                close()
            }
        }.build()
        return _TextOutdent!!
    }

@Suppress("ObjectPropertyName")
private var _TextOutdent: ImageVector? = null
