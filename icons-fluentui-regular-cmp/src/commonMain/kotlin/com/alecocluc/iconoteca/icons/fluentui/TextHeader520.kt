package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextHeader520: ImageVector
    get() {
        if (_TextHeader520 != null) {
            return _TextHeader520!!
        }
        _TextHeader520 = ImageVector.Builder(
            name = "TextHeader520",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.25f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(13.1f)
                lineToRelative(-0.3f, 2.99f)
                horizontalLineToRelative(0.7f)
                curveToRelative(0.65f, -0.01f, 1.45f, 0f, 1.84f, 0.05f)
                lineToRelative(0.22f, 0.04f)
                arcToRelative(4.25f, 4.25f, 0f, true, true, -4.5f, 6.3f)
                lineToRelative(-0.03f, -0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.9f, -0.4f)
                lineToRelative(0.1f, 0.15f)
                arcToRelative(3.24f, 3.24f, 0f, false, false, 5.94f, -1.33f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -2.6f, -3.64f)
                lineToRelative(-0.17f, -0.03f)
                curveToRelative(-0.3f, -0.04f, -1.02f, -0.05f, -1.7f, -0.05f)
                lineToRelative(-0.87f, 0.01f)
                horizontalLineToRelative(-0.34f)
                lineToRelative(-0.02f, 0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.52f, -0.44f)
                verticalLineToRelative(-0.11f)
                lineToRelative(0.4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, -0.45f)
                horizontalLineToRelative(4.6f)
                close()
                moveTo(9.5f, 4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(10f)
                horizontalLineTo(3f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(9f)
                horizontalLineToRelative(6f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _TextHeader520!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader520: ImageVector? = null
