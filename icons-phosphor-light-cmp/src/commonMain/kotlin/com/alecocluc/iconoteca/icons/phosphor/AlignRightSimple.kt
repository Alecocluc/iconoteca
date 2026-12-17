package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.AlignRightSimple: ImageVector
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
            ) {
                moveTo(230f, 56f)
                verticalLineTo(200f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveTo(198f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(32f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(96f)
                arcTo(14f, 14f, 0f, false, true, 32f, 82f)
                horizontalLineTo(184f)
                arcTo(14f, 14f, 0f, false, true, 198f, 96f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(32f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(64f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(184f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                close()
            }
        }.build()
        return _AlignRightSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AlignRightSimple: ImageVector? = null
