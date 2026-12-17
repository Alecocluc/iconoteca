package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TextHFour: ImageVector
    get() {
        if (_TextHFour != null) {
            return _TextHFour!!
        }
        _TextHFour = ImageVector.Builder(
            name = "TextHFour",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(248f, 64f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(56f)
                horizontalLineTo(240f)
                arcTo(8f, 8f, 0f, false, true, 248f, 64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152f, 56f)
                verticalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(124f)
                horizontalLineTo(48f)
                verticalLineToRelative(52f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(52f)
                horizontalLineToRelative(88f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(96f, 112f)
                horizontalLineToRelative(-8f)
                verticalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(24f)
                horizontalLineTo(195.1f)
                lineToRelative(20.49f, -61.47f)
                arcToRelative(8f, 8f, 0f, false, false, -15.18f, -5.06f)
                lineToRelative(-24f, 72f)
                arcTo(8f, 8f, 0f, false, false, 184f, 184f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(184f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _TextHFour!!
    }

@Suppress("ObjectPropertyName")
private var _TextHFour: ImageVector? = null
