package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Desktop: ImageVector
    get() {
        if (_Desktop != null) {
            return _Desktop!!
        }
        _Desktop = ImageVector.Builder(
            name = "Desktop",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 36f)
                horizontalLineTo(48f)
                arcTo(28f, 28f, 0f, false, false, 20f, 64f)
                verticalLineTo(172f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineToRelative(68f)
                verticalLineToRelative(12f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(140f)
                verticalLineTo(200f)
                horizontalLineToRelative(68f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                verticalLineTo(64f)
                arcTo(28f, 28f, 0f, false, false, 208f, 36f)
                close()
                moveTo(48f, 60f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(72f)
                horizontalLineTo(44f)
                verticalLineTo(64f)
                arcTo(4f, 4f, 0f, false, true, 48f, 60f)
                close()
                moveTo(208f, 176f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(160f)
                horizontalLineTo(212f)
                verticalLineToRelative(12f)
                arcTo(4f, 4f, 0f, false, true, 208f, 176f)
                close()
            }
        }.build()
        return _Desktop!!
    }

@Suppress("ObjectPropertyName")
private var _Desktop: ImageVector? = null
