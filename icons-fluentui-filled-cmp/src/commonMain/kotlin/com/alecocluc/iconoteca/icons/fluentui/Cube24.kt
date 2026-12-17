package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Cube24: ImageVector
    get() {
        if (_Cube24 != null) {
            return _Cube24!!
        }
        _Cube24 = ImageVector.Builder(
            name = "Cube24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.4f, 2.51f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -2.8f, 0f)
                lineTo(3.1f, 5.55f)
                curveToRelative(-0.67f, 0.27f, -1.1f, 0.91f, -1.1f, 1.62f)
                verticalLineToRelative(9.66f)
                curveToRelative(0f, 0.7f, 0.43f, 1.35f, 1.1f, 1.62f)
                lineToRelative(7.5f, 3.04f)
                curveToRelative(0.9f, 0.36f, 1.9f, 0.36f, 2.8f, 0f)
                lineToRelative(7.5f, -3.04f)
                curveToRelative(0.67f, -0.27f, 1.1f, -0.91f, 1.1f, -1.62f)
                verticalLineTo(7.17f)
                curveToRelative(0f, -0.71f, -0.43f, -1.35f, -1.1f, -1.62f)
                lineToRelative(-7.5f, -3.04f)
                close()
                moveTo(6.06f, 7.98f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.97f, -0.43f)
                lineTo(12f, 9.44f)
                lineToRelative(4.98f, -1.9f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.54f, 1.41f)
                lineToRelative(-4.77f, 1.8f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                verticalLineToRelative(-5.5f)
                lineToRelative(-4.77f, -1.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.43f, -0.97f)
                close()
            }
        }.build()
        return _Cube24!!
    }

@Suppress("ObjectPropertyName")
private var _Cube24: ImageVector? = null
