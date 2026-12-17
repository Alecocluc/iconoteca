package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.AlignRightSimple: ImageVector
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
                moveTo(228f, 56f)
                verticalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveTo(196f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(96f)
                arcTo(12f, 12f, 0f, false, true, 32f, 84f)
                horizontalLineTo(184f)
                arcTo(12f, 12f, 0f, false, true, 196f, 96f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                close()
            }
        }.build()
        return _AlignRightSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AlignRightSimple: ImageVector? = null
