package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.AlignRightSimple: ImageVector
    get() {
        if (_AlignRightSimple != null) {
            return _AlignRightSimple!!
        }
        _AlignRightSimple = ImageVector.Builder(
            name = "AlignRightSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(184f)
                arcTo(8f, 8f, 0f, false, true, 192f, 96f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 56f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(200f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(32f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(96f)
                arcTo(16f, 16f, 0f, false, true, 32f, 80f)
                horizontalLineTo(184f)
                arcTo(16f, 16f, 0f, false, true, 200f, 96f)
                close()
                moveToRelative(-16f, 0f)
                horizontalLineTo(32f)
                verticalLineToRelative(64f)
                horizontalLineTo(184f)
                close()
            }
        }.build()
        return _AlignRightSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AlignRightSimple: ImageVector? = null
