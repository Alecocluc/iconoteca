package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Screencast: ImageVector
    get() {
        if (_Screencast != null) {
            return _Screencast!!
        }
        _Screencast = ImageVector.Builder(
            name = "Screencast",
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
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(72f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, true, 40f, 44f)
                horizontalLineTo(216f)
                arcTo(12f, 12f, 0f, false, true, 228f, 56f)
                close()
                moveTo(32f, 188f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                arcTo(20f, 20f, 0f, false, false, 32f, 188f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                arcToRelative(44.05f, 44.05f, 0f, false, true, 44f, 44f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                arcTo(52.06f, 52.06f, 0f, false, false, 32f, 156f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                arcToRelative(76.08f, 76.08f, 0f, false, true, 76f, 76f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                arcTo(84.09f, 84.09f, 0f, false, false, 32f, 124f)
                close()
            }
        }.build()
        return _Screencast!!
    }

@Suppress("ObjectPropertyName")
private var _Screencast: ImageVector? = null
