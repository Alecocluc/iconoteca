package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.MagicWand: ImageVector
    get() {
        if (_MagicWand != null) {
            return _MagicWand!!
        }
        _MagicWand = ImageVector.Builder(
            name = "MagicWand",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(48f, 64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(72f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(56f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(88f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(72f)
                horizontalLineTo(56f)
                arcTo(8f, 8f, 0f, false, true, 48f, 64f)
                close()
                moveTo(184f, 192f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(-8f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(-8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(56f, -48f)
                horizontalLineTo(224f)
                verticalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(16f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(160f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(219.31f, 80f)
                lineTo(80f, 219.31f)
                arcToRelative(16f, 16f, 0f, false, true, -22.62f, 0f)
                lineTo(36.68f, 198.63f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, -22.63f)
                lineTo(176f, 36.69f)
                arcToRelative(16f, 16f, 0f, false, true, 22.63f, 0f)
                lineToRelative(20.68f, 20.68f)
                arcTo(16f, 16f, 0f, false, true, 219.31f, 80f)
                close()
                moveToRelative(-54.63f, 32f)
                lineTo(144f, 91.31f)
                lineToRelative(-96f, 96f)
                lineTo(68.68f, 208f)
                close()
                moveTo(208f, 68.69f)
                lineTo(187.31f, 48f)
                lineToRelative(-32f, 32f)
                lineTo(176f, 100.69f)
                close()
            }
        }.build()
        return _MagicWand!!
    }

@Suppress("ObjectPropertyName")
private var _MagicWand: ImageVector? = null
