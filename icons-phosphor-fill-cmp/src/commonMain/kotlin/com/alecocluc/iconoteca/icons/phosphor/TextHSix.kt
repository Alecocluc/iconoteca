package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.TextHSix: ImageVector
    get() {
        if (_TextHSix != null) {
            return _TextHSix!!
        }
        _TextHSix = ImageVector.Builder(
            name = "TextHSix",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 152f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 192f, 152f)
                close()
                moveTo(224f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, true, 48f, 32f)
                horizontalLineTo(208f)
                arcTo(16f, 16f, 0f, false, true, 224f, 48f)
                close()
                moveTo(128f, 80f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(32f)
                horizontalLineTo(72f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(128f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                close()
                moveToRelative(80f, 72f)
                arcToRelative(32f, 32f, 0f, false, false, -32f, -32f)
                lineToRelative(11.55f, -20f)
                arcToRelative(8f, 8f, 0f, false, false, -13.86f, -8f)
                lineToRelative(-25.4f, 44f)
                lineToRelative(-0.14f, 0.27f)
                arcTo(32f, 32f, 0f, true, false, 208f, 152f)
                close()
            }
        }.build()
        return _TextHSix!!
    }

@Suppress("ObjectPropertyName")
private var _TextHSix: ImageVector? = null
