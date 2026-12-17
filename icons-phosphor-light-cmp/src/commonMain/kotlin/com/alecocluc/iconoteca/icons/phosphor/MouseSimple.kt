package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MouseSimple: ImageVector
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
            ) {
                moveTo(144f, 18f)
                horizontalLineTo(112f)
                arcTo(62.07f, 62.07f, 0f, false, false, 50f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(62.07f, 62.07f, 0f, false, false, 62f, 62f)
                horizontalLineToRelative(32f)
                arcToRelative(62.07f, 62.07f, 0f, false, false, 62f, -62f)
                verticalLineTo(80f)
                arcTo(62.07f, 62.07f, 0f, false, false, 144f, 18f)
                close()
                moveToRelative(50f, 158f)
                arcToRelative(50.06f, 50.06f, 0f, false, true, -50f, 50f)
                horizontalLineTo(112f)
                arcToRelative(50.06f, 50.06f, 0f, false, true, -50f, -50f)
                verticalLineTo(80f)
                arcToRelative(50.06f, 50.06f, 0f, false, true, 50f, -50f)
                horizontalLineToRelative(32f)
                arcToRelative(50.06f, 50.06f, 0f, false, true, 50f, 50f)
                close()
                moveTo(134f, 64f)
                verticalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
            }
        }.build()
        return _MouseSimple!!
    }

@Suppress("ObjectPropertyName")
private var _MouseSimple: ImageVector? = null
