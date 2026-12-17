package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Watch: ImageVector
    get() {
        if (_Watch != null) {
            return _Watch!!
        }
        _Watch = ImageVector.Builder(
            name = "Watch",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 128f)
                arcToRelative(72f, 72f, 0f, true, true, -72f, -72f)
                arcTo(72f, 72f, 0f, false, true, 200f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 128f)
                arcToRelative(79.94f, 79.94f, 0f, false, false, -32.7f, -64.47f)
                lineToRelative(-6.24f, -34.38f)
                arcTo(16f, 16f, 0f, false, false, 153.32f, 16f)
                horizontalLineTo(102.68f)
                arcTo(16f, 16f, 0f, false, false, 86.94f, 29.15f)
                lineTo(80.7f, 63.53f)
                arcToRelative(79.9f, 79.9f, 0f, false, false, 0f, 128.94f)
                lineToRelative(6.24f, 34.38f)
                arcTo(16f, 16f, 0f, false, false, 102.68f, 240f)
                horizontalLineToRelative(50.64f)
                arcToRelative(16f, 16f, 0f, false, false, 15.74f, -13.15f)
                lineToRelative(6.24f, -34.38f)
                arcTo(79.94f, 79.94f, 0f, false, false, 208f, 128f)
                close()
                moveTo(102.68f, 32f)
                horizontalLineToRelative(50.64f)
                lineToRelative(3.91f, 21.55f)
                arcToRelative(79.75f, 79.75f, 0f, false, false, -58.46f, 0f)
                close()
                moveTo(64f, 128f)
                arcToRelative(64f, 64f, 0f, true, true, 64f, 64f)
                arcTo(64.07f, 64.07f, 0f, false, true, 64f, 128f)
                close()
                moveToRelative(89.32f, 96f)
                horizontalLineTo(102.68f)
                lineToRelative(-3.91f, -21.55f)
                arcToRelative(79.75f, 79.75f, 0f, false, false, 58.46f, 0f)
                close()
                moveTo(120f, 128f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(32f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(128f)
                arcTo(8f, 8f, 0f, false, true, 120f, 128f)
                close()
            }
        }.build()
        return _Watch!!
    }

@Suppress("ObjectPropertyName")
private var _Watch: ImageVector? = null
