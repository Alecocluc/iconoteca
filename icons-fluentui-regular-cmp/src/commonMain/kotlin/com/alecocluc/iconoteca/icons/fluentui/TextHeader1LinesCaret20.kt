package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextHeader1LinesCaret20: ImageVector
    get() {
        if (_TextHeader1LinesCaret20 != null) {
            return _TextHeader1LinesCaret20!!
        }
        _TextHeader1LinesCaret20 = ImageVector.Builder(
            name = "TextHeader1LinesCaret20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                verticalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                verticalLineTo(5f)
                horizontalLineTo(3f)
                verticalLineTo(2.5f)
                close()
                moveTo(10.61f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.39f, 0.49f)
                verticalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(3.91f)
                arcToRelative(4.57f, 4.57f, 0f, false, true, -0.76f, 0.53f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.45f, -0.89f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0.12f, -0.07f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0.86f, -0.75f)
                curveToRelative(0.11f, -0.14f, 0.21f, -0.29f, 0.3f, -0.45f)
                arcTo(0.5f, 0.5f, 0f, false, true, 10.6f, 2f)
                close()
                moveToRelative(3.44f, 2.45f)
                curveToRelative(0.1f, -0.28f, 0.35f, -0.46f, 0.62f, -0.46f)
                horizontalLineToRelative(2.66f)
                curveToRelative(0.27f, 0f, 0.52f, 0.18f, 0.62f, 0.46f)
                curveToRelative(0.1f, 0.28f, 0.05f, 0.6f, -0.15f, 0.82f)
                lineToRelative(-1.33f, 1.5f)
                curveToRelative(-0.26f, 0.3f, -0.68f, 0.3f, -0.94f, 0f)
                lineToRelative(-1.33f, -1.5f)
                arcToRelative(0.82f, 0.82f, 0f, false, true, -0.15f, -0.82f)
                close()
                moveTo(2f, 16.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(0.5f, -4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-15f)
                close()
            }
        }.build()
        return _TextHeader1LinesCaret20!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader1LinesCaret20: ImageVector? = null
