package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Dumbbell16: ImageVector
    get() {
        if (_Dumbbell16 != null) {
            return _Dumbbell16!!
        }
        _Dumbbell16 = ImageVector.Builder(
            name = "Dumbbell16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.75f, 2.04f)
                arcToRelative(1.72f, 1.72f, 0f, false, false, -2.6f, 0.2f)
                arcToRelative(2.08f, 2.08f, 0f, false, false, -1.84f, 3.53f)
                lineToRelative(0.88f, 0.88f)
                lineToRelative(-0.84f, 0.83f)
                lineToRelative(1.19f, 1.18f)
                lineToRelative(0.83f, -0.83f)
                lineToRelative(0.88f, 0.88f)
                arcToRelative(2.09f, 2.09f, 0f, false, false, 3.53f, -1.85f)
                lineToRelative(0.2f, -0.16f)
                curveToRelative(0.66f, -0.68f, 0.66f, -1.76f, 0f, -2.44f)
                lineToRelative(-0.53f, -0.51f)
                lineToRelative(0.46f, -0.46f)
                arcToRelative(0.84f, 0.84f, 0f, false, false, -1.19f, -1.18f)
                lineToRelative(-0.45f, 0.45f)
                lineToRelative(-0.52f, -0.52f)
                close()
                moveToRelative(0.28f, 3.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-1.1f, -1.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.71f)
                lineToRelative(1.1f, 1.1f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.51f, 0f, 0.7f)
                close()
                moveTo(2.82f, 7.3f)
                arcToRelative(2.09f, 2.09f, 0f, false, true, 2.95f, 0f)
                lineToRelative(2.94f, 2.94f)
                arcToRelative(2.09f, 2.09f, 0f, false, true, -1.85f, 3.53f)
                lineToRelative(-0.16f, 0.2f)
                curveToRelative(-0.68f, 0.66f, -1.76f, 0.66f, -2.44f, 0f)
                lineToRelative(-0.51f, -0.53f)
                lineToRelative(-0.47f, 0.47f)
                arcToRelative(0.84f, 0.84f, 0f, true, true, -1.19f, -1.18f)
                lineToRelative(0.47f, -0.47f)
                lineToRelative(-0.52f, -0.52f)
                arcToRelative(1.72f, 1.72f, 0f, false, true, 0.2f, -2.6f)
                curveToRelative(-0.12f, -0.65f, 0.08f, -1.34f, 0.58f, -1.84f)
                close()
                moveToRelative(2.6f, 4.38f)
                lineToRelative(-1.1f, -1.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.72f, 0.7f)
                lineToRelative(1.1f, 1.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.72f, -0.7f)
                close()
            }
        }.build()
        return _Dumbbell16!!
    }

@Suppress("ObjectPropertyName")
private var _Dumbbell16: ImageVector? = null
