package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SurfaceEarbuds20: ImageVector
    get() {
        if (_SurfaceEarbuds20 != null) {
            return _SurfaceEarbuds20!!
        }
        _SurfaceEarbuds20 = ImageVector.Builder(
            name = "SurfaceEarbuds20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.55f, 14.03f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, 2.9f, 4.24f)
                lineToRelative(-1.4f, 0.57f)
                arcToRelative(2f, 2f, 0f, false, true, -2.37f, -0.66f)
                lineToRelative(-0.27f, -0.37f)
                arcToRelative(2f, 2f, 0f, false, true, 0.06f, -2.44f)
                lineToRelative(1.08f, -1.34f)
                close()
                moveToRelative(5.7f, -5.53f)
                arcToRelative(4.75f, 4.75f, 0f, true, true, 0f, 9.5f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, 0f, -9.5f)
                close()
                moveTo(5.75f, 1f)
                curveToRelative(0.2f, 0f, 0.39f, 0.01f, 0.58f, 0.03f)
                lineToRelative(0.28f, 0.05f)
                lineToRelative(-0.14f, 0.04f)
                arcTo(3.72f, 3.72f, 0f, false, false, 4.54f, 6.6f)
                arcToRelative(3.65f, 3.65f, 0f, false, false, 5.75f, 0.56f)
                arcTo(4.75f, 4.75f, 0f, true, true, 5.75f, 1f)
                close()
                moveToRelative(5.37f, 0.46f)
                lineToRelative(0.09f, 0.1f)
                lineToRelative(0.09f, 0.12f)
                lineToRelative(0.44f, 0.65f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.03f, 1.72f)
                lineToRelative(-0.09f, 0.12f)
                lineToRelative(-1.88f, 2.18f)
                arcToRelative(2.65f, 2.65f, 0f, false, true, -4.26f, -0.18f)
                arcToRelative(2.72f, 2.72f, 0f, false, true, 1.43f, -4.1f)
                lineToRelative(2.62f, -0.97f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.59f, 0.36f)
                close()
                moveToRelative(-1.14f, 0.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.2f, 0.61f)
                lineToRelative(0.03f, 0.08f)
                lineToRelative(0.26f, 0.43f)
                lineToRelative(0.06f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.84f, -0.5f)
                lineToRelative(-0.04f, -0.09f)
                lineToRelative(-0.26f, -0.43f)
                lineToRelative(-0.05f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.64f, -0.1f)
                close()
            }
        }.build()
        return _SurfaceEarbuds20!!
    }

@Suppress("ObjectPropertyName")
private var _SurfaceEarbuds20: ImageVector? = null
