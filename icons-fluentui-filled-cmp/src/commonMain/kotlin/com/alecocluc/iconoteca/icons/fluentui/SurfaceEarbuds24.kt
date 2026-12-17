package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SurfaceEarbuds24: ImageVector
    get() {
        if (_SurfaceEarbuds24 != null) {
            return _SurfaceEarbuds24!!
        }
        _SurfaceEarbuds24 = ImageVector.Builder(
            name = "SurfaceEarbuds24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.11f, 17.24f)
                arcToRelative(7f, 7f, 0f, false, false, 3.41f, 4.84f)
                lineToRelative(-2.47f, 0.82f)
                arcToRelative(2f, 2f, 0f, false, true, -2.32f, -0.83f)
                lineToRelative(-0.43f, -0.69f)
                arcToRelative(2f, 2f, 0f, false, true, 0.22f, -2.42f)
                lineToRelative(1.59f, -1.72f)
                close()
                moveTo(17f, 10f)
                arcToRelative(6f, 6f, 0f, true, true, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                close()
                moveTo(7f, 1f)
                curveToRelative(0.21f, 0f, 0.43f, 0.01f, 0.63f, 0.03f)
                lineToRelative(-0.35f, 0.12f)
                arcTo(4.53f, 4.53f, 0f, false, false, 4.7f, 7.92f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 7.16f, 0.58f)
                lineTo(13f, 7.3f)
                arcTo(6f, 6f, 0f, true, true, 7f, 1f)
                close()
                moveToRelative(5.8f, 0.65f)
                lineToRelative(0.1f, 0.13f)
                lineToRelative(0.1f, 0.13f)
                lineToRelative(0.64f, 1.02f)
                arcToRelative(2f, 2f, 0f, false, true, -0.11f, 2.3f)
                lineToRelative(-0.11f, 0.14f)
                lineToRelative(-2.29f, 2.45f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -4.5f, -5.3f)
                curveToRelative(0.31f, -0.19f, 0.64f, -0.33f, 0.97f, -0.42f)
                lineToRelative(3.08f, -1.02f)
                arcToRelative(2f, 2f, 0f, false, true, 2.12f, 0.57f)
                close()
                moveToRelative(-2.45f, 1.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.26f, 0.95f)
                lineToRelative(0.05f, 0.1f)
                lineToRelative(0.27f, 0.39f)
                lineToRelative(0.06f, 0.09f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.24f, -0.83f)
                lineToRelative(-0.06f, -0.1f)
                lineToRelative(-0.26f, -0.38f)
                lineToRelative(-0.07f, -0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.97f, -0.11f)
                close()
            }
        }.build()
        return _SurfaceEarbuds24!!
    }

@Suppress("ObjectPropertyName")
private var _SurfaceEarbuds24: ImageVector? = null
