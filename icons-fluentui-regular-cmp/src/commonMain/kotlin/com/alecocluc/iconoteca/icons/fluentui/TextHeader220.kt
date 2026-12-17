package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextHeader220: ImageVector
    get() {
        if (_TextHeader220 != null) {
            return _TextHeader220!!
        }
        _TextHeader220 = ImageVector.Builder(
            name = "TextHeader220",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveToRelative(5f, -0.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 18f, 7f)
                curveToRelative(0f, 1.04f, -0.45f, 1.84f, -1.07f, 2.51f)
                curveToRelative(-0.6f, 0.65f, -1.4f, 1.22f, -2.13f, 1.77f)
                curveToRelative(-1.38f, 1.03f, -2.57f, 2.05f, -2.77f, 3.72f)
                horizontalLineToRelative(5.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                curveToRelative(0f, -2.52f, 1.7f, -3.9f, 3.2f, -5.03f)
                curveToRelative(0.77f, -0.57f, 1.47f, -1.07f, 2f, -1.64f)
                curveToRelative(0.5f, -0.55f, 0.8f, -1.12f, 0.8f, -1.83f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -4.97f, -0.42f)
                lineToRelative(-0.02f, 0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.96f, -0.26f)
                lineToRelative(0.06f, -0.3f)
                arcTo(3.5f, 3.5f, 0f, false, true, 14.5f, 3.5f)
                close()
            }
        }.build()
        return _TextHeader220!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader220: ImageVector? = null
