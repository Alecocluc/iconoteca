package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Toolbox: ImageVector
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
                moveTo(224f, 68f)
                horizontalLineTo(172f)
                verticalLineTo(56f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(104f)
                arcTo(20f, 20f, 0f, false, false, 84f, 56f)
                verticalLineTo(68f)
                horizontalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 20f, 80f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(80f)
                arcTo(12f, 12f, 0f, false, false, 224f, 68f)
                close()
                moveTo(92f, 56f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineTo(68f)
                horizontalLineTo(92f)
                close()
                moveTo(32f, 76f)
                horizontalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(36f)
                horizontalLineTo(188f)
                verticalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(12f)
                horizontalLineTo(76f)
                verticalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(12f)
                horizontalLineTo(28f)
                verticalLineTo(80f)
                arcTo(4f, 4f, 0f, false, true, 32f, 76f)
                close()
                moveTo(224f, 196f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(124f)
                horizontalLineTo(68f)
                verticalLineToRelative(12f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(124f)
                horizontalLineTo(180f)
                verticalLineToRelative(12f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(124f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(68f)
                arcTo(4f, 4f, 0f, false, true, 224f, 196f)
                close()
            }
        }.build()
        return _Toolbox!!
    }

@Suppress("ObjectPropertyName")
private var _Toolbox: ImageVector? = null
