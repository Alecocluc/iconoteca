package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Anchor: ImageVector
    get() {
        if (_Anchor != null) {
            return _Anchor!!
        }
        _Anchor = ImageVector.Builder(
            name = "Anchor",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(152f, 56f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 152f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 136f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, 40f)
                arcToRelative(47.79f, 47.79f, 0f, false, false, -32f, 12.27f)
                verticalLineTo(128f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(136f)
                verticalLineTo(87f)
                arcToRelative(32f, 32f, 0f, true, false, -16f, 0f)
                verticalLineToRelative(25f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(68.27f)
                arcTo(47.79f, 47.79f, 0f, false, false, 88f, 184f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, -40f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                arcToRelative(56.06f, 56.06f, 0f, false, false, 56f, 56f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, -32f)
                arcToRelative(56.06f, 56.06f, 0f, false, false, 56f, -56f)
                arcTo(8f, 8f, 0f, false, false, 216f, 136f)
                close()
                moveTo(112f, 56f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 112f, 56f)
                close()
            }
        }.build()
        return _Anchor!!
    }

@Suppress("ObjectPropertyName")
private var _Anchor: ImageVector? = null
