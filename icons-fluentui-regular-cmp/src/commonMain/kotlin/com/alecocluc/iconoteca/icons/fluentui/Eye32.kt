package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Eye32: ImageVector
    get() {
        if (_Eye32 != null) {
            return _Eye32!!
        }
        _Eye32 = ImageVector.Builder(
            name = "Eye32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(28.03f, 17.29f)
                arcTo(1f, 1f, 0f, false, false, 29f, 18f)
                verticalLineToRelative(-0.01f)
                arcToRelative(1f, 1f, 0f, false, false, 0.96f, -1.28f)
                curveTo(29.92f, 16.61f, 26.61f, 6f, 16f, 6f)
                curveTo(5.38f, 6f, 2.07f, 16.61f, 2.04f, 16.72f)
                arcToRelative(1f, 1f, 0f, false, false, 1.92f, 0.57f)
                curveTo(4.06f, 16.91f, 6.89f, 8f, 16f, 8f)
                curveToRelative(9.1f, 0f, 11.91f, 8.9f, 12.03f, 9.29f)
                close()
                moveTo(12f, 18f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(4f, -6f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
            }
        }.build()
        return _Eye32!!
    }

@Suppress("ObjectPropertyName")
private var _Eye32: ImageVector? = null
