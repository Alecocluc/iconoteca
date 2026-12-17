package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CrownSubtract20: ImageVector
    get() {
        if (_CrownSubtract20 != null) {
            return _CrownSubtract20!!
        }
        _CrownSubtract20 = ImageVector.Builder(
            name = "CrownSubtract20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.74f, 5.31f)
                lineTo(6.6f, 8.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.62f, 0.14f)
                lineTo(3.86f, 7.12f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -1.67f, 0.85f)
                lineTo(3.9f, 16f)
                curveToRelative(0.12f, 0.58f, 0.63f, 0.99f, 1.22f, 0.99f)
                horizontalLineTo(9.6f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 7.81f, -7.17f)
                lineToRelative(0.4f, -1.86f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -1.67f, -0.85f)
                lineTo(14f, 8.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.62f, -0.14f)
                lineTo(11.26f, 5.3f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -2.53f, 0f)
                close()
                moveTo(14.5f, 19f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveTo(12f, 14.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _CrownSubtract20!!
    }

@Suppress("ObjectPropertyName")
private var _CrownSubtract20: ImageVector? = null
