package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextCaseLowercase16: ImageVector
    get() {
        if (_TextCaseLowercase16 != null) {
            return _TextCaseLowercase16!!
        }
        _TextCaseLowercase16 = ImageVector.Builder(
            name = "TextCaseLowercase16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 2.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(4.6f)
                curveToRelative(0.42f, -0.38f, 0.94f, -0.6f, 1.5f, -0.6f)
                curveToRelative(1.38f, 0f, 2.5f, 1.34f, 2.5f, 3f)
                reflectiveCurveToRelative(-1.12f, 3f, -2.5f, 3f)
                curveToRelative(-0.56f, 0f, -1.08f, -0.22f, -1.5f, -0.6f)
                verticalLineToRelative(0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(2f, 9.5f)
                curveToRelative(0.67f, 0f, 1.5f, -0.72f, 1.5f, -2f)
                reflectiveCurveToRelative(-0.83f, -2f, -1.5f, -2f)
                reflectiveCurveToRelative(-1.5f, 0.72f, -1.5f, 2f)
                reflectiveCurveToRelative(0.83f, 2f, 1.5f, 2f)
                close()
                moveTo(7f, 8.7f)
                verticalLineToRelative(3.81f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.43f, 0.49f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.43f)
                verticalLineToRelative(-0.14f)
                curveToRelative(-0.66f, 0.38f, -1.27f, 0.57f, -1.83f, 0.57f)
                arcTo(2.09f, 2.09f, 0f, false, true, 2f, 10.83f)
                curveToRelative(0f, -1.15f, 0.8f, -2f, 2.1f, -2.16f)
                arcToRelative(5.02f, 5.02f, 0f, false, true, 1.9f, 0.14f)
                curveToRelative(0f, -0.74f, -0.37f, -1.1f, -1.2f, -1.14f)
                curveToRelative(-0.63f, -0.04f, -1.08f, 0.05f, -1.35f, 0.24f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.57f, -0.82f)
                curveToRelative(0.44f, -0.3f, 1.03f, -0.44f, 1.79f, -0.43f)
                horizontalLineToRelative(0.19f)
                curveToRelative(1.3f, 0.07f, 2.08f, 0.83f, 2.14f, 2.04f)
                close()
                moveTo(5.8f, 9.82f)
                arcToRelative(4.04f, 4.04f, 0f, false, false, -1.57f, -0.13f)
                curveToRelative(-0.82f, 0.1f, -1.23f, 0.53f, -1.23f, 1.17f)
                curveToRelative(0f, 0.73f, 0.47f, 1.16f, 1.17f, 1.16f)
                arcToRelative(3.2f, 3.2f, 0f, false, false, 1.66f, -0.64f)
                lineToRelative(0.17f, -0.11f)
                verticalLineToRelative(-1.4f)
                lineToRelative(-0.2f, -0.05f)
                close()
            }
        }.build()
        return _TextCaseLowercase16!!
    }

@Suppress("ObjectPropertyName")
private var _TextCaseLowercase16: ImageVector? = null
