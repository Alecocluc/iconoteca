package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.AlignLeftSimple: ImageVector
    get() {
        if (_AlignLeftSimple != null) {
            return _AlignLeftSimple!!
        }
        _AlignLeftSimple = ImageVector.Builder(
            name = "AlignLeftSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(36f, 56f)
                verticalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveTo(236f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(96f)
                arcTo(12f, 12f, 0f, false, true, 72f, 84f)
                horizontalLineTo(224f)
                arcTo(12f, 12f, 0f, false, true, 236f, 96f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                close()
            }
        }.build()
        return _AlignLeftSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AlignLeftSimple: ImageVector? = null
