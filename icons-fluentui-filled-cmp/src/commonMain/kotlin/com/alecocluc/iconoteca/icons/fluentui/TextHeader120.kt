package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextHeader120: ImageVector
    get() {
        if (_TextHeader120 != null) {
            return _TextHeader120!!
        }
        _TextHeader120 = ImageVector.Builder(
            name = "TextHeader120",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveToRelative(7.11f, 0f)
                curveToRelative(0.37f, 0.06f, 0.64f, 0.38f, 0.64f, 0.75f)
                verticalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(7.46f)
                arcToRelative(9.48f, 9.48f, 0f, false, true, -1.81f, 1.65f)
                lineToRelative(-0.07f, 0.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.8f, -1.27f)
                lineToRelative(0.4f, -0.28f)
                arcToRelative(7.73f, 7.73f, 0f, false, false, 2.3f, -3.01f)
                lineToRelative(0.01f, -0.06f)
                curveToRelative(0.11f, -0.35f, 0.46f, -0.58f, 0.83f, -0.52f)
                close()
            }
        }.build()
        return _TextHeader120!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader120: ImageVector? = null
