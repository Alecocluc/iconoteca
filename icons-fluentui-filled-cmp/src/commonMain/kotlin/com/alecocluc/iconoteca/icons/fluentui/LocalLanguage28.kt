package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocalLanguage28: ImageVector
    get() {
        if (_LocalLanguage28 != null) {
            return _LocalLanguage28!!
        }
        _LocalLanguage28 = ImageVector.Builder(
            name = "LocalLanguage28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.83f, -0.32f, 1.42f, -0.8f, 1.82f)
                curveToRelative(-0.5f, 0.41f, -1.26f, 0.68f, -2.2f, 0.68f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                curveToRelative(1.3f, 0f, 2.54f, -0.37f, 3.47f, -1.14f)
                arcTo(4.23f, 4.23f, 0f, false, false, 20f, 6.5f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(-2.07f, 5.61f)
                arcToRelative(1f, 1f, 0f, false, false, -1.85f, 0f)
                lineToRelative(-7f, 17f)
                arcToRelative(1f, 1f, 0f, true, false, 1.84f, 0.77f)
                lineTo(5.73f, 21f)
                horizontalLineToRelative(8.54f)
                lineToRelative(1.8f, 4.4f)
                arcToRelative(1f, 1f, 0f, true, false, 1.86f, -0.77f)
                lineToRelative(-1.96f, -4.76f)
                arcToRelative(1f, 1f, 0f, false, false, -0.2f, -0.47f)
                lineTo(10.94f, 7.6f)
                close()
                moveTo(13.45f, 19f)
                horizontalLineToRelative(-6.9f)
                lineTo(10f, 10.62f)
                lineTo(13.45f, 19f)
                close()
                moveTo(22f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _LocalLanguage28!!
    }

@Suppress("ObjectPropertyName")
private var _LocalLanguage28: ImageVector? = null
