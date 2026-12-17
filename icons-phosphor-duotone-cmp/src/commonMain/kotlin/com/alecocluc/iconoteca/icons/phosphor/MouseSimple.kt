package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.MouseSimple: ImageVector
    get() {
        if (_MouseSimple != null) {
            return _MouseSimple!!
        }
        _MouseSimple = ImageVector.Builder(
            name = "MouseSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(56f, 56f, 0f, false, true, -56f, 56f)
                horizontalLineTo(112f)
                arcToRelative(56f, 56f, 0f, false, true, -56f, -56f)
                verticalLineTo(80f)
                arcToRelative(56f, 56f, 0f, false, true, 56f, -56f)
                horizontalLineToRelative(32f)
                arcTo(56f, 56f, 0f, false, true, 200f, 80f)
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
                moveToRelative(48f, 160f)
                arcToRelative(48.05f, 48.05f, 0f, false, true, -48f, 48f)
                horizontalLineTo(112f)
                arcToRelative(48.05f, 48.05f, 0f, false, true, -48f, -48f)
                verticalLineTo(80f)
                arcToRelative(48.05f, 48.05f, 0f, false, true, 48f, -48f)
                horizontalLineToRelative(32f)
                arcToRelative(48.05f, 48.05f, 0f, false, true, 48f, 48f)
                close()
                moveTo(136f, 64f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _MouseSimple!!
    }

@Suppress("ObjectPropertyName")
private var _MouseSimple: ImageVector? = null
