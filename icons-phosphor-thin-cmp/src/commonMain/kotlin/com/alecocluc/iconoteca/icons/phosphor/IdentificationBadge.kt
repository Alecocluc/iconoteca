package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.IdentificationBadge: ImageVector
    get() {
        if (_IdentificationBadge != null) {
            return _IdentificationBadge!!
        }
        _IdentificationBadge = ImageVector.Builder(
            name = "IdentificationBadge",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(146.7f, 166.75f)
                arcToRelative(36f, 36f, 0f, true, false, -37.4f, 0f)
                arcTo(63.61f, 63.61f, 0f, false, false, 76.8f, 189.6f)
                arcToRelative(4f, 4f, 0f, false, false, 6.4f, 4.8f)
                arcToRelative(56f, 56f, 0f, false, true, 89.6f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 6.4f, -4.8f)
                arcTo(63.65f, 63.65f, 0f, false, false, 146.7f, 166.75f)
                close()
                moveTo(100f, 136f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, 28f)
                arcTo(28f, 28f, 0f, false, true, 100f, 136f)
                close()
                moveTo(200f, 28f)
                horizontalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 44f, 40f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 200f, 28f)
                close()
                moveToRelative(4f, 188f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(92f, 64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(96f)
                arcTo(4f, 4f, 0f, false, true, 92f, 64f)
                close()
            }
        }.build()
        return _IdentificationBadge!!
    }

@Suppress("ObjectPropertyName")
private var _IdentificationBadge: ImageVector? = null
