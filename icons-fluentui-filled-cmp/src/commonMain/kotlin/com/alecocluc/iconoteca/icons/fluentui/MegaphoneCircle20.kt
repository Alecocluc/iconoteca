package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MegaphoneCircle20: ImageVector
    get() {
        if (_MegaphoneCircle20 != null) {
            return _MegaphoneCircle20!!
        }
        _MegaphoneCircle20 = ImageVector.Builder(
            name = "MegaphoneCircle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(7f, 12.02f)
                lineToRelative(-1.17f, -0.42f)
                curveToRelative(-0.5f, -0.17f, -0.83f, -0.64f, -0.83f, -1.17f)
                verticalLineToRelative(-0.85f)
                curveToRelative(0f, -0.53f, 0.33f, -1f, 0.83f, -1.18f)
                lineToRelative(6.5f, -2.33f)
                curveToRelative(0.81f, -0.29f, 1.67f, 0.32f, 1.67f, 1.18f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.87f, -0.86f, 1.47f, -1.67f, 1.18f)
                lineToRelative(-1.38f, -0.5f)
                arcTo(2f, 2f, 0f, false, true, 7f, 13f)
                verticalLineToRelative(-0.98f)
                close()
                moveToRelative(3f, 1.07f)
                arcTo(1f, 1f, 0f, false, true, 8f, 13f)
                verticalLineToRelative(-0.62f)
                lineToRelative(2f, 0.71f)
                close()
            }
        }.build()
        return _MegaphoneCircle20!!
    }

@Suppress("ObjectPropertyName")
private var _MegaphoneCircle20: ImageVector? = null
