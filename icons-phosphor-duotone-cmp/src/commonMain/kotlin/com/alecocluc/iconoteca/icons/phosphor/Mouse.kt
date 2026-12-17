package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Mouse: ImageVector
    get() {
        if (_Mouse != null) {
            return _Mouse!!
        }
        _Mouse = ImageVector.Builder(
            name = "Mouse",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 24f)
                verticalLineToRelative(88f)
                horizontalLineTo(56f)
                verticalLineTo(80f)
                arcToRelative(56f, 56f, 0f, false, true, 56f, -56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 16f)
                horizontalLineTo(112f)
                arcTo(64.07f, 64.07f, 0f, false, false, 48f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(64.07f, 64.07f, 0f, false, false, 64f, 64f)
                horizontalLineToRelative(32f)
                arcToRelative(64.07f, 64.07f, 0f, false, false, 64f, -64f)
                verticalLineTo(80f)
                arcTo(64.07f, 64.07f, 0f, false, false, 144f, 16f)
                close()
                moveToRelative(48f, 64f)
                verticalLineToRelative(24f)
                horizontalLineTo(136f)
                verticalLineTo(32f)
                horizontalLineToRelative(8f)
                arcTo(48.05f, 48.05f, 0f, false, true, 192f, 80f)
                close()
                moveTo(112f, 32f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(72f)
                horizontalLineTo(64f)
                verticalLineTo(80f)
                arcTo(48.05f, 48.05f, 0f, false, true, 112f, 32f)
                close()
                moveToRelative(32f, 192f)
                horizontalLineTo(112f)
                arcToRelative(48.05f, 48.05f, 0f, false, true, -48f, -48f)
                verticalLineTo(120f)
                horizontalLineTo(192f)
                verticalLineToRelative(56f)
                arcTo(48.05f, 48.05f, 0f, false, true, 144f, 224f)
                close()
            }
        }.build()
        return _Mouse!!
    }

@Suppress("ObjectPropertyName")
private var _Mouse: ImageVector? = null
