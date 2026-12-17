package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextHeader2Lines24: ImageVector
    get() {
        if (_TextHeader2Lines24 != null) {
            return _TextHeader2Lines24!!
        }
        _TextHeader2Lines24 = ImageVector.Builder(
            name = "TextHeader2Lines24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.2f, 3.58f)
                curveToRelative(-0.65f, -0.25f, -1.46f, 0.11f, -1.77f, 0.77f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.36f, -0.63f)
                arcToRelative(2.95f, 2.95f, 0f, false, true, 3.67f, -1.54f)
                arcToRelative(2.83f, 2.83f, 0f, false, true, 1.4f, 4.12f)
                curveToRelative(-0.32f, 0.49f, -0.74f, 0.9f, -1.16f, 1.27f)
                lineToRelative(-0.8f, 0.64f)
                lineToRelative(-0.46f, 0.37f)
                curveToRelative(-0.4f, 0.33f, -0.7f, 0.62f, -0.92f, 0.91f)
                verticalLineToRelative(0.01f)
                horizontalLineToRelative(3.45f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                curveToRelative(0f, -0.65f, 0.26f, -1.2f, 0.6f, -1.65f)
                curveToRelative(0.32f, -0.44f, 0.75f, -0.83f, 1.17f, -1.17f)
                lineTo(13.3f, 7f)
                lineToRelative(0.7f, -0.57f)
                curveToRelative(0.38f, -0.33f, 0.68f, -0.63f, 0.87f, -0.94f)
                curveToRelative(0.42f, -0.65f, 0.11f, -1.6f, -0.67f, -1.9f)
                close()
                moveTo(3.5f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                verticalLineTo(5.5f)
                horizontalLineToRelative(-4f)
                verticalLineTo(2.75f)
                close()
                moveToRelative(-1.5f, 17f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(2.75f, 14f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(2.75f)
                close()
            }
        }.build()
        return _TextHeader2Lines24!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader2Lines24: ImageVector? = null
