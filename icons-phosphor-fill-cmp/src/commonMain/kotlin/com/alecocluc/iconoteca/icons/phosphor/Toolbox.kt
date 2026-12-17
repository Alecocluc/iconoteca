package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Toolbox: ImageVector
    get() {
        if (_Toolbox != null) {
            return _Toolbox!!
        }
        _Toolbox = ImageVector.Builder(
            name = "Toolbox",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 64f)
                horizontalLineTo(176f)
                verticalLineTo(56f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, -24f)
                horizontalLineTo(104f)
                arcTo(24f, 24f, 0f, false, false, 80f, 56f)
                verticalLineToRelative(8f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 16f, 80f)
                verticalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(64f)
                verticalLineTo(96.27f)
                arcTo(8.17f, 8.17f, 0f, false, true, 71.47f, 88f)
                arcTo(8f, 8f, 0f, false, true, 80f, 96f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(96f)
                verticalLineTo(96.27f)
                arcTo(8.17f, 8.17f, 0f, false, true, 183.47f, 88f)
                arcTo(8f, 8f, 0f, false, true, 192f, 96f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(44f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(80f)
                arcTo(16f, 16f, 0f, false, false, 224f, 64f)
                close()
                moveToRelative(-64f, 0f)
                horizontalLineTo(96f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                close()
                moveToRelative(80f, 68f)
                verticalLineToRelative(60f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(32f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(132f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(64f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 8.53f, 8f)
                arcTo(8.17f, 8.17f, 0f, false, false, 80f, 143.73f)
                verticalLineTo(128f)
                horizontalLineToRelative(96f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 8.53f, 8f)
                arcToRelative(8.17f, 8.17f, 0f, false, false, 7.47f, -8.25f)
                verticalLineTo(128f)
                horizontalLineToRelative(44f)
                arcTo(4f, 4f, 0f, false, true, 240f, 132f)
                close()
            }
        }.build()
        return _Toolbox!!
    }

@Suppress("ObjectPropertyName")
private var _Toolbox: ImageVector? = null
