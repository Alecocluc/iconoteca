package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocalLanguage20: ImageVector
    get() {
        if (_LocalLanguage20 != null) {
            return _LocalLanguage20!!
        }
        _LocalLanguage20 = ImageVector.Builder(
            name = "LocalLanguage20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.74f, 1.99f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(2.76f)
                verticalLineToRelative(1.26f)
                curveToRelative(0f, 0.55f, -0.2f, 0.98f, -0.48f, 1.27f)
                curveToRelative(-0.29f, 0.29f, -0.71f, 0.48f, -1.27f, 0.48f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                curveToRelative(0.92f, 0f, 1.74f, -0.32f, 2.33f, -0.92f)
                curveToRelative(0.6f, -0.6f, 0.92f, -1.42f, 0.92f, -2.33f)
                verticalLineToRelative(-2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                lineToRelative(-3.5f, -0.01f)
                close()
                moveTo(8.2f, 5.46f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.38f, 0f)
                lineToRelative(-3.3f, 7.98f)
                lineToRelative(-0.01f, 0.03f)
                lineToRelative(-1.44f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.38f, 0.57f)
                lineToRelative(1.26f, -3.05f)
                horizontalLineToRelative(5.6f)
                lineToRelative(1.26f, 3.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.38f, -0.57f)
                lineTo(8.2f, 5.46f)
                close()
                moveTo(9.7f, 13f)
                horizontalLineTo(5.31f)
                lineTo(7.5f, 7.71f)
                lineTo(9.68f, 13f)
                close()
                moveTo(15.74f, 2f)
                curveToRelative(0.42f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(6f)
                horizontalLineToRelative(0.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-0.76f)
                verticalLineToRelative(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _LocalLanguage20!!
    }

@Suppress("ObjectPropertyName")
private var _LocalLanguage20: ImageVector? = null
