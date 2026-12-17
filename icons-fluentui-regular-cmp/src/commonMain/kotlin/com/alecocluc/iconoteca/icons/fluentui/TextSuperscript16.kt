package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextSuperscript16: ImageVector
    get() {
        if (_TextSuperscript16 != null) {
            return _TextSuperscript16!!
        }
        _TextSuperscript16 = ImageVector.Builder(
            name = "TextSuperscript16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                curveToRelative(0f, 0.26f, -0.08f, 0.4f, -0.19f, 0.5f)
                curveToRelative(-0.1f, 0.1f, -0.2f, 0.17f, -0.35f, 0.26f)
                lineToRelative(-0.24f, 0.15f)
                curveTo(11.36f, 4f, 11f, 4.77f, 11f, 5.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1.4f)
                arcToRelative(1.8f, 1.8f, 0f, false, true, 0.81f, -0.84f)
                curveToRelative(0.17f, -0.11f, 0.42f, -0.27f, 0.6f, -0.45f)
                curveToRelative(0.29f, -0.29f, 0.49f, -0.67f, 0.49f, -1.21f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
                moveToRelative(-2f, 2f)
                curveToRelative(0f, -0.5f, 0.12f, -1.01f, 0.36f, -1.48f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.23f, 0.15f)
                lineTo(6.5f, 7.25f)
                lineTo(2.87f, 3.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.74f, 0.66f)
                lineTo(5.83f, 8f)
                lineToRelative(-3.7f, 4.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.74f, 0.66f)
                lineTo(6.5f, 8.75f)
                lineToRelative(3.63f, 4.08f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.74f, -0.66f)
                lineTo(7.17f, 8f)
                lineToRelative(2.86f, -3.22f)
                arcTo(1.5f, 1.5f, 0f, false, true, 10f, 4.5f)
                close()
            }
        }.build()
        return _TextSuperscript16!!
    }

@Suppress("ObjectPropertyName")
private var _TextSuperscript16: ImageVector? = null
