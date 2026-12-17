package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextSubscript16: ImageVector
    get() {
        if (_TextSubscript16 != null) {
            return _TextSubscript16!!
        }
        _TextSubscript16 = ImageVector.Builder(
            name = "TextSubscript16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.17f, 3.13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.04f)
                lineTo(6.5f, 7.25f)
                lineToRelative(3.63f, -4.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.74f, 0.66f)
                lineTo(7.17f, 8f)
                lineToRelative(2.85f, 3.2f)
                lineToRelative(-0.02f, 0.3f)
                curveToRelative(0f, 0.47f, 0.22f, 0.9f, 0.56f, 1.17f)
                curveToRelative(-0.07f, 0.1f, -0.13f, 0.2f, -0.18f, 0.31f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.25f, -0.15f)
                lineTo(6.5f, 8.75f)
                lineToRelative(-3.63f, 4.08f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.74f, -0.66f)
                lineTo(5.83f, 8f)
                lineToRelative(-3.7f, -4.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.04f, -0.7f)
                close()
                moveTo(12f, 11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                curveToRelative(0f, 0.26f, -0.08f, 0.4f, -0.19f, 0.5f)
                curveToRelative(-0.1f, 0.1f, -0.2f, 0.17f, -0.35f, 0.26f)
                lineToRelative(-0.24f, 0.15f)
                curveTo(11.36f, 13f, 11f, 13.77f, 11f, 14.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1.4f)
                curveToRelative(0.12f, -0.25f, 0.32f, -0.52f, 0.68f, -0.76f)
                lineToRelative(0.13f, -0.08f)
                curveToRelative(0.17f, -0.11f, 0.42f, -0.27f, 0.6f, -0.45f)
                curveToRelative(0.29f, -0.29f, 0.49f, -0.67f, 0.49f, -1.21f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
            }
        }.build()
        return _TextSubscript16!!
    }

@Suppress("ObjectPropertyName")
private var _TextSubscript16: ImageVector? = null
