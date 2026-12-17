package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextSubscript16: ImageVector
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
                moveTo(2f, 2.94f)
                arcTo(0.75f, 0.75f, 0f, false, true, 3.06f, 3f)
                lineTo(6.5f, 6.87f)
                lineTo(9.94f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.12f, 1f)
                lineTo(7.5f, 8f)
                lineToRelative(2.38f, 2.67f)
                curveToRelative(-0.09f, 0.26f, -0.13f, 0.54f, -0.13f, 0.83f)
                curveToRelative(0f, 0.47f, 0.19f, 0.9f, 0.49f, 1.21f)
                lineToRelative(-0.2f, 0.39f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -0.1f)
                lineTo(6.5f, 9.13f)
                lineTo(3.06f, 13f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.12f, -1f)
                lineTo(5.5f, 8f)
                lineTo(1.94f, 4f)
                arcTo(0.75f, 0.75f, 0f, false, true, 2f, 2.94f)
                close()
                moveToRelative(10.25f, 8.56f)
                arcToRelative(0.25f, 0.25f, 0f, true, true, 0.5f, 0f)
                curveToRelative(0f, 0.1f, -0.02f, 0.17f, -0.03f, 0.2f)
                arcToRelative(0.36f, 0.36f, 0f, false, true, -0.09f, 0.12f)
                arcToRelative(7.61f, 7.61f, 0f, false, true, -0.35f, 0.26f)
                horizontalLineToRelative(-0.01f)
                lineToRelative(-0.2f, 0.13f)
                arcToRelative(2.76f, 2.76f, 0f, false, false, -1.32f, 2.29f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-0.93f)
                arcToRelative(1.99f, 1.99f, 0f, false, true, 0.45f, -0.37f)
                curveToRelative(0.18f, -0.1f, 0.46f, -0.29f, 0.67f, -0.5f)
                curveToRelative(0.33f, -0.32f, 0.56f, -0.77f, 0.56f, -1.38f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, -3.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
            }
        }.build()
        return _TextSubscript16!!
    }

@Suppress("ObjectPropertyName")
private var _TextSubscript16: ImageVector? = null
