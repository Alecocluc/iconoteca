package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShieldKeyhole16: ImageVector
    get() {
        if (_ShieldKeyhole16 != null) {
            return _ShieldKeyhole16!!
        }
        _ShieldKeyhole16 = ImageVector.Builder(
            name = "ShieldKeyhole16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.14f, 2.04f)
                curveToRelative(0.18f, -0.12f, 0.31f, -0.22f, 0.4f, -0.3f)
                lineToRelative(0.1f, -0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.71f, 0f)
                lineToRelative(0.11f, 0.1f)
                lineToRelative(0.4f, 0.3f)
                arcToRelative(8.7f, 8.7f, 0f, false, false, 3.78f, 1.4f)
                arcToRelative(7.89f, 7.89f, 0f, false, false, 0.8f, 0.06f)
                horizontalLineToRelative(0.05f)
                arcTo(0.5f, 0.5f, 0f, false, true, 14f, 4f)
                verticalLineToRelative(2.76f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -3.68f, 6.45f)
                lineToRelative(-2.06f, 1.22f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.51f, 0f)
                lineToRelative(-2.06f, -1.22f)
                arcTo(7.5f, 7.5f, 0f, false, true, 2f, 6.76f)
                verticalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, -0.5f)
                horizontalLineToRelative(0.06f)
                arcToRelative(5.17f, 5.17f, 0f, false, false, 0.8f, -0.07f)
                arcToRelative(9.27f, 9.27f, 0f, false, false, 3.78f, -1.39f)
                close()
                moveToRelative(2.11f, 5.21f)
                arcTo(1.25f, 1.25f, 0f, true, false, 7.5f, 8.4f)
                verticalLineToRelative(1.1f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineTo(8.4f)
                curveToRelative(0.44f, -0.2f, 0.75f, -0.64f, 0.75f, -1.15f)
                close()
            }
        }.build()
        return _ShieldKeyhole16!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldKeyhole16: ImageVector? = null
