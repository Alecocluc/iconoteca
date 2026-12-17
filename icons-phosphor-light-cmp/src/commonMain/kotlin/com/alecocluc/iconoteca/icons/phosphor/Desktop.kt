package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Desktop: ImageVector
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
                moveTo(208f, 42f)
                horizontalLineTo(48f)
                arcTo(22f, 22f, 0f, false, false, 26f, 64f)
                verticalLineTo(176f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, 22f)
                horizontalLineToRelative(74f)
                verticalLineToRelative(20f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(134f)
                verticalLineTo(198f)
                horizontalLineToRelative(74f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, -22f)
                verticalLineTo(64f)
                arcTo(22f, 22f, 0f, false, false, 208f, 42f)
                close()
                moveTo(48f, 54f)
                horizontalLineTo(208f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                verticalLineToRelative(82f)
                horizontalLineTo(38f)
                verticalLineTo(64f)
                arcTo(10f, 10f, 0f, false, true, 48f, 54f)
                close()
                moveTo(208f, 186f)
                horizontalLineTo(48f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, -10f)
                verticalLineTo(158f)
                horizontalLineTo(218f)
                verticalLineToRelative(18f)
                arcTo(10f, 10f, 0f, false, true, 208f, 186f)
                close()
            }
        }.build()
        return _Desktop!!
    }

@Suppress("ObjectPropertyName")
private var _Desktop: ImageVector? = null
