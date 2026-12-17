package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Incognito32: ImageVector
    get() {
        if (_Incognito32 != null) {
            return _Incognito32!!
        }
        _Incognito32 = ImageVector.Builder(
            name = "Incognito32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 16f)
                arcToRelative(6f, 6f, 0f, true, true, -5.92f, 7f)
                horizontalLineToRelative(-4.16f)
                arcToRelative(6f, 6f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(4.16f)
                arcTo(6f, 6f, 0f, false, true, 24f, 16f)
                close()
                moveTo(8f, 18f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(16f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(-8f, -7f)
                arcToRelative(59.82f, 59.82f, 0f, false, true, 12.24f, 1.29f)
                lineToRelative(0.75f, 0.17f)
                lineToRelative(0.2f, 0.06f)
                horizontalLineToRelative(0.05f)
                lineToRelative(0.02f, 0.01f)
                lineToRelative(0.1f, 0.04f)
                arcToRelative(1f, 1f, 0f, false, true, -0.52f, 1.92f)
                lineToRelative(-0.1f, -0.03f)
                horizontalLineTo(28.68f)
                arcToRelative(13.42f, 13.42f, 0f, false, false, -0.87f, -0.22f)
                curveToRelative(-0.62f, -0.13f, -1.52f, -0.32f, -2.66f, -0.5f)
                arcToRelative(57.82f, 57.82f, 0f, false, false, -18.3f, 0f)
                arcToRelative(47.03f, 47.03f, 0f, false, false, -3.53f, 0.71f)
                lineToRelative(-0.05f, 0.01f)
                arcToRelative(1f, 1f, 0f, false, true, -0.53f, -1.92f)
                lineToRelative(0.02f, -0.01f)
                lineToRelative(0.05f, -0.01f)
                lineToRelative(0.2f, -0.06f)
                lineToRelative(0.75f, -0.17f)
                arcTo(59.82f, 59.82f, 0f, false, true, 16f, 11f)
                close()
                moveToRelative(4.63f, -8f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.18f, 2.83f)
                lineToRelative(1.12f, 2.8f)
                lineToRelative(0.03f, 0.1f)
                arcToRelative(1f, 1f, 0f, false, true, -1.85f, 0.73f)
                lineToRelative(-0.04f, -0.09f)
                lineToRelative(-1.12f, -2.8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 20.63f, 5f)
                horizontalLineToRelative(-9.26f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.24f, 1.4f)
                lineToRelative(-0.08f, 0.17f)
                lineToRelative(-1.12f, 2.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.86f, -0.74f)
                lineToRelative(1.12f, -2.8f)
                lineToRelative(0.14f, -0.31f)
                arcTo(4.5f, 4.5f, 0f, false, true, 11.37f, 3f)
                horizontalLineToRelative(9.26f)
                close()
            }
        }.build()
        return _Incognito32!!
    }

@Suppress("ObjectPropertyName")
private var _Incognito32: ImageVector? = null
