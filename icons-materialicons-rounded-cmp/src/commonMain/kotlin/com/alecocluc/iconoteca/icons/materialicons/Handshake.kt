package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Handshake: ImageVector
    get() {
        if (_Handshake != null) {
            return _Handshake!!
        }
        _Handshake = ImageVector.Builder(
            name = "Handshake",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.48f, 10.41f)
                curveToRelative(-0.39f, 0.39f, -1.04f, 0.39f, -1.43f, 0f)
                lineToRelative(-4.47f, -4.46f)
                lineToRelative(-7.05f, 7.04f)
                lineToRelative(-0.66f, -0.63f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -4.24f)
                lineToRelative(4.24f, -4.24f)
                arcToRelative(3f, 3f, 0f, false, true, 4.24f, 0f)
                lineTo(16.48f, 9f)
                curveToRelative(0.39f, 0.39f, 0.39f, 1.02f, 0f, 1.41f)
                close()
                moveToRelative(0.7f, -2.12f)
                curveToRelative(0.78f, 0.78f, 0.78f, 2.05f, 0f, 2.83f)
                curveToRelative(-1.27f, 1.27f, -2.61f, 0.22f, -2.83f, 0f)
                lineToRelative(-3.76f, -3.76f)
                lineToRelative(-5.57f, 5.57f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.42f, 0f)
                lineToRelative(4.62f, -4.62f)
                lineToRelative(0.71f, 0.71f)
                lineToRelative(-4.62f, 4.62f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.42f, 0f)
                lineToRelative(4.62f, -4.62f)
                lineToRelative(0.71f, 0.71f)
                lineToRelative(-4.62f, 4.62f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, 1.41f)
                lineToRelative(4.62f, -4.62f)
                lineToRelative(0.71f, 0.71f)
                lineToRelative(-4.62f, 4.62f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, 1.41f)
                lineToRelative(8.32f, -8.34f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -4.24f)
                lineToRelative(-4.24f, -4.24f)
                arcToRelative(3.001f, 3.001f, 0f, false, false, -4.18f, -0.06f)
                lineToRelative(4.47f, 4.47f)
                close()
            }
        }.build()
        return _Handshake!!
    }

@Suppress("ObjectPropertyName")
private var _Handshake: ImageVector? = null
