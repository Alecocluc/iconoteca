package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TextB: ImageVector
    get() {
        if (_TextB != null) {
            return _TextB!!
        }
        _TextB = ImageVector.Builder(
            name = "TextB",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 160f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, 40f)
                horizontalLineTo(72f)
                verticalLineTo(48f)
                horizontalLineToRelative(68f)
                arcToRelative(36f, 36f, 0f, false, true, 0f, 72f)
                horizontalLineToRelative(12f)
                arcTo(40f, 40f, 0f, false, true, 192f, 160f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(170.48f, 115.7f)
                arcTo(44f, 44f, 0f, false, false, 140f, 40f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(80f)
                arcToRelative(48f, 48f, 0f, false, false, 18.48f, -92.3f)
                close()
                moveTo(80f, 56f)
                horizontalLineToRelative(60f)
                arcToRelative(28f, 28f, 0f, false, true, 0f, 56f)
                horizontalLineTo(80f)
                close()
                moveToRelative(72f, 136f)
                horizontalLineTo(80f)
                verticalLineTo(128f)
                horizontalLineToRelative(72f)
                arcToRelative(32f, 32f, 0f, false, true, 0f, 64f)
                close()
            }
        }.build()
        return _TextB!!
    }

@Suppress("ObjectPropertyName")
private var _TextB: ImageVector? = null
