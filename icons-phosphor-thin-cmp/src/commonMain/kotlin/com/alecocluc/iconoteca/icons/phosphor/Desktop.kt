package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Desktop: ImageVector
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
                moveTo(208f, 44f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 64f)
                verticalLineTo(176f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(76f)
                verticalLineToRelative(24f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(132f)
                verticalLineTo(196f)
                horizontalLineToRelative(76f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, false, 208f, 44f)
                close()
                moveTo(48f, 52f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(84f)
                horizontalLineTo(36f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, true, 48f, 52f)
                close()
                moveTo(208f, 188f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(156f)
                horizontalLineTo(220f)
                verticalLineToRelative(20f)
                arcTo(12f, 12f, 0f, false, true, 208f, 188f)
                close()
            }
        }.build()
        return _Desktop!!
    }

@Suppress("ObjectPropertyName")
private var _Desktop: ImageVector? = null
