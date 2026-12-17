package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.KeyReturn: ImageVector
    get() {
        if (_KeyReturn != null) {
            return _KeyReturn!!
        }
        _KeyReturn = ImageVector.Builder(
            name = "KeyReturn",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 104f)
                verticalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(89.66f)
                lineToRelative(17.17f, 17.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineToRelative(-24f, -24f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.66f)
                lineToRelative(24f, -24f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 5.66f)
                lineTo(89.66f, 132f)
                horizontalLineTo(172f)
                verticalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(48f, -48f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, true, 40f, 44f)
                horizontalLineTo(216f)
                arcTo(12f, 12f, 0f, false, true, 228f, 56f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                close()
            }
        }.build()
        return _KeyReturn!!
    }

@Suppress("ObjectPropertyName")
private var _KeyReturn: ImageVector? = null
