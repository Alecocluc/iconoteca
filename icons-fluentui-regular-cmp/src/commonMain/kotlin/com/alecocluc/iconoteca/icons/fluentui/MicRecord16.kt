package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicRecord16: ImageVector
    get() {
        if (_MicRecord16 != null) {
            return _MicRecord16!!
        }
        _MicRecord16 = ImageVector.Builder(
            name = "MicRecord16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 6f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
                moveToRelative(-8f, -0.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 2.04f, 3.18f)
                curveToRelative(0.05f, 0.4f, 0.14f, 0.8f, 0.28f, 1.16f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 8f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(4f, -5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9f, 4.5f)
                verticalLineToRelative(0.7f)
                curveToRelative(-0.35f, 0.1f, -0.68f, 0.24f, -1f, 0.4f)
                verticalLineTo(4.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                verticalLineTo(8f)
                curveToRelative(0f, 0.31f, 0.1f, 0.6f, 0.26f, 0.84f)
                curveToRelative(-0.12f, 0.37f, -0.2f, 0.77f, -0.24f, 1.18f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 8f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 2f)
                close()
            }
        }.build()
        return _MicRecord16!!
    }

@Suppress("ObjectPropertyName")
private var _MicRecord16: ImageVector? = null
