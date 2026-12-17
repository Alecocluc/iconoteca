package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Command: ImageVector
    get() {
        if (_Command != null) {
            return _Command!!
        }
        _Command = ImageVector.Builder(
            name = "Command",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 76f)
                horizontalLineToRelative(0f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, 28f)
                horizontalLineTo(152f)
                verticalLineTo(76f)
                arcToRelative(28f, 28f, 0f, false, true, 28f, -28f)
                horizontalLineToRelative(0f)
                arcTo(28f, 28f, 0f, false, true, 208f, 76f)
                close()
                moveTo(76f, 48f)
                horizontalLineToRelative(0f)
                arcTo(28f, 28f, 0f, false, false, 48f, 76f)
                horizontalLineToRelative(0f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineToRelative(28f)
                verticalLineTo(76f)
                arcTo(28f, 28f, 0f, false, false, 76f, 48f)
                close()
                moveTo(180f, 152f)
                horizontalLineTo(152f)
                verticalLineToRelative(28f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineToRelative(0f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                horizontalLineToRelative(0f)
                arcTo(28f, 28f, 0f, false, false, 180f, 152f)
                close()
                moveTo(48f, 180f)
                horizontalLineToRelative(0f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineToRelative(0f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                verticalLineTo(152f)
                horizontalLineTo(76f)
                arcTo(28f, 28f, 0f, false, false, 48f, 180f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 144f)
                horizontalLineTo(160f)
                verticalLineTo(112f)
                horizontalLineToRelative(20f)
                arcToRelative(36f, 36f, 0f, true, false, -36f, -36f)
                verticalLineTo(96f)
                horizontalLineTo(112f)
                verticalLineTo(76f)
                arcToRelative(36f, 36f, 0f, true, false, -36f, 36f)
                horizontalLineTo(96f)
                verticalLineToRelative(32f)
                horizontalLineTo(76f)
                arcToRelative(36f, 36f, 0f, true, false, 36f, 36f)
                verticalLineTo(160f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(20f)
                arcToRelative(36f, 36f, 0f, true, false, 36f, -36f)
                close()
                moveTo(160f, 76f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, 20f)
                horizontalLineTo(160f)
                close()
                moveTo(56f, 76f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                verticalLineTo(96f)
                horizontalLineTo(76f)
                arcTo(20f, 20f, 0f, false, true, 56f, 76f)
                close()
                moveTo(96f, 180f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, -20f)
                horizontalLineTo(96f)
                close()
                moveToRelative(16f, -68f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(32f)
                horizontalLineTo(112f)
                close()
                moveToRelative(68f, 88f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(160f)
                horizontalLineToRelative(20f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, 40f)
                close()
            }
        }.build()
        return _Command!!
    }

@Suppress("ObjectPropertyName")
private var _Command: ImageVector? = null
