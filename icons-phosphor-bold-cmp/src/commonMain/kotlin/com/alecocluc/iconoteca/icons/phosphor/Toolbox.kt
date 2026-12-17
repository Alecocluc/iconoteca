package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Toolbox: ImageVector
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
                horizontalLineTo(180f)
                verticalLineTo(56f)
                arcToRelative(28f, 28f, 0f, false, false, -28f, -28f)
                horizontalLineTo(104f)
                arcTo(28f, 28f, 0f, false, false, 76f, 56f)
                verticalLineToRelative(8f)
                horizontalLineTo(32f)
                arcTo(20f, 20f, 0f, false, false, 12f, 84f)
                verticalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(224f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(84f)
                arcTo(20f, 20f, 0f, false, false, 224f, 64f)
                close()
                moveTo(100f, 56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(8f)
                horizontalLineTo(100f)
                close()
                moveTo(220f, 88f)
                verticalLineToRelative(32f)
                horizontalLineTo(196f)
                verticalLineToRelative(-4f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(4f)
                horizontalLineTo(84f)
                verticalLineToRelative(-4f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(4f)
                horizontalLineTo(36f)
                verticalLineTo(88f)
                close()
                moveTo(36f, 188f)
                verticalLineTo(144f)
                horizontalLineTo(60f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(88f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(44f)
                close()
            }
        }.build()
        return _Toolbox!!
    }

@Suppress("ObjectPropertyName")
private var _Toolbox: ImageVector? = null
