package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Spiral: ImageVector
    get() {
        if (_Spiral != null) {
            return _Spiral!!
        }
        _Spiral = ImageVector.Builder(
            name = "Spiral",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(250f, 138f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                arcToRelative(94.11f, 94.11f, 0f, false, false, -94f, -94f)
                arcToRelative(84.09f, 84.09f, 0f, false, false, -84f, 84f)
                arcToRelative(74.09f, 74.09f, 0f, false, false, 74f, 74f)
                arcToRelative(64.07f, 64.07f, 0f, false, false, 64f, -64f)
                arcToRelative(54.06f, 54.06f, 0f, false, false, -54f, -54f)
                arcToRelative(44.05f, 44.05f, 0f, false, false, -44f, 44f)
                arcToRelative(34f, 34f, 0f, false, false, 34f, 34f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                arcToRelative(4f, 4f, 0f, false, false, -2.82f, 1.17f)
                arcTo(12f, 12f, 0f, false, true, 124f, 148f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                arcToRelative(28f, 28f, 0f, false, true, 28f, -28f)
                arcToRelative(38f, 38f, 0f, false, true, 38f, 38f)
                arcToRelative(48.05f, 48.05f, 0f, false, true, -48f, 48f)
                arcToRelative(58.07f, 58.07f, 0f, false, true, -58f, -58f)
                arcToRelative(68.07f, 68.07f, 0f, false, true, 68f, -68f)
                arcToRelative(78.09f, 78.09f, 0f, false, true, 78f, 78f)
                arcToRelative(88.1f, 88.1f, 0f, false, true, -88f, 88f)
                arcToRelative(98.11f, 98.11f, 0f, false, true, -98f, -98f)
                arcTo(108.12f, 108.12f, 0f, false, true, 132f, 20f)
                arcTo(118.13f, 118.13f, 0f, false, true, 250f, 138f)
                close()
            }
        }.build()
        return _Spiral!!
    }

@Suppress("ObjectPropertyName")
private var _Spiral: ImageVector? = null
