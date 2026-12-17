package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SnippetFolder: ImageVector
    get() {
        if (_SnippetFolder != null) {
            return _SnippetFolder!!
        }
        _SnippetFolder = ImageVector.Builder(
            name = "SnippetFolder",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.88f, 10.5f)
                lineToRelative(1.62f, 1.62f)
                verticalLineToRelative(3.38f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(1.38f)
                close()
                moveTo(22f, 8f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                lineToRelative(0.01f, -12f)
                curveToRelative(0f, -1.1f, 0.89f, -2f, 1.99f, -2f)
                horizontalLineToRelative(5.17f)
                curveToRelative(0.53f, 0f, 1.04f, 0.21f, 1.41f, 0.59f)
                lineTo(12f, 6f)
                horizontalLineToRelative(8f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                close()
                moveToRelative(-3f, 3.91f)
                curveToRelative(0f, -0.27f, -0.11f, -0.52f, -0.29f, -0.71f)
                lineTo(16.8f, 9.29f)
                curveToRelative(-0.19f, -0.18f, -0.45f, -0.29f, -0.71f, -0.29f)
                horizontalLineTo(14f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(4f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-4.09f)
                close()
            }
        }.build()
        return _SnippetFolder!!
    }

@Suppress("ObjectPropertyName")
private var _SnippetFolder: ImageVector? = null
