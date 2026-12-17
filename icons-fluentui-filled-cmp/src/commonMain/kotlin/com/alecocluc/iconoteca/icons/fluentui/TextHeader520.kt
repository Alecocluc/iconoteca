package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextHeader520: ImageVector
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
                moveTo(17.33f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4f)
                lineToRelative(-0.25f, 2.49f)
                horizontalLineToRelative(0.44f)
                curveToRelative(0.64f, 0f, 1.45f, 0f, 1.82f, 0.05f)
                lineToRelative(0.22f, 0.04f)
                arcToRelative(4.25f, 4.25f, 0f, true, true, -4.32f, 6.56f)
                lineToRelative(-0.13f, -0.2f)
                lineToRelative(-0.04f, -0.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.28f, -0.78f)
                lineToRelative(0.04f, 0.07f)
                lineToRelative(0.09f, 0.12f)
                arcToRelative(2.74f, 2.74f, 0f, false, false, 5f, -1.16f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -2.07f, -3.05f)
                lineToRelative(-0.28f, -0.05f)
                curveToRelative(-0.23f, -0.04f, -0.92f, -0.05f, -1.61f, -0.04f)
                horizontalLineToRelative(-1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.77f, -0.82f)
                lineToRelative(0.4f, -4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, -0.67f)
                horizontalLineToRelative(4.68f)
                close()
                moveTo(9.25f, 4f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(10.5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(9f)
                horizontalLineToRelative(5f)
                verticalLineTo(4.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _TextHeader520!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader520: ImageVector? = null
