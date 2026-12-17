package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Screencast: ImageVector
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
                moveTo(56f, 208f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                arcTo(24f, 24f, 0f, false, true, 56f, 208f)
                close()
                moveTo(32f, 152f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                arcToRelative(40f, 40f, 0f, false, true, 40f, 40f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcTo(56.06f, 56.06f, 0f, false, false, 32f, 152f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                arcToRelative(72.08f, 72.08f, 0f, false, true, 72f, 72f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcTo(88.1f, 88.1f, 0f, false, false, 32f, 120f)
                close()
                moveTo(216f, 40f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                arcTo(104.11f, 104.11f, 0f, false, true, 136f, 208f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(72f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 216f, 40f)
                close()
            }
        }.build()
        return _Screencast!!
    }

@Suppress("ObjectPropertyName")
private var _Screencast: ImageVector? = null
