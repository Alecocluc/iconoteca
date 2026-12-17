package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Gavel16: ImageVector
    get() {
        if (_Gavel16 != null) {
            return _Gavel16!!
        }
        _Gavel16 = ImageVector.Builder(
            name = "Gavel16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.77f, 1.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.32f, 0.25f)
                lineToRelative(0.18f, 0.28f)
                lineToRelative(-4.24f, 4.24f)
                lineToRelative(-0.28f, -0.18f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.25f, -2.32f)
                lineTo(6.77f, 1.5f)
                close()
                moveToRelative(-0.88f, 5.32f)
                lineTo(9.82f, 2.9f)
                lineToRelative(1.23f, 1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.15f, 0.16f)
                lineToRelative(1.91f, 1.23f)
                lineToRelative(-3.93f, 3.93f)
                lineToRelative(-1.23f, -1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, -0.16f)
                lineTo(5.89f, 6.82f)
                close()
                moveToRelative(3.84f, 4.15f)
                lineToRelative(0.18f, 0.28f)
                curveToRelative(0.52f, 0.8f, 1.65f, 0.93f, 2.32f, 0.25f)
                lineToRelative(2.27f, -2.27f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.25f, -2.32f)
                lineToRelative(-0.28f, -0.18f)
                lineToRelative(-4.24f, 4.24f)
                close()
                moveTo(5.88f, 8.01f)
                lineToRelative(-4.44f, 4.43f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 2.12f, 2.12f)
                lineTo(8f, 10.13f)
                lineToRelative(-0.84f, -1.3f)
                lineToRelative(-1.28f, -0.82f)
                close()
                moveTo(10f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _Gavel16!!
    }

@Suppress("ObjectPropertyName")
private var _Gavel16: ImageVector? = null
