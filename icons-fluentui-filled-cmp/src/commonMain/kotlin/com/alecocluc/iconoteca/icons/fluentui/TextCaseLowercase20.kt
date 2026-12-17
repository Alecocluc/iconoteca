package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextCaseLowercase20: ImageVector
    get() {
        if (_TextCaseLowercase20 != null) {
            return _TextCaseLowercase20!!
        }
        _TextCaseLowercase20 = ImageVector.Builder(
            name = "TextCaseLowercase20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.75f, 3.25f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(4.66f)
                curveTo(13f, 8.24f, 13.6f, 8f, 14.25f, 8f)
                curveToRelative(1.66f, 0f, 3f, 1.57f, 3f, 3.5f)
                reflectiveCurveToRelative(-1.34f, 3.5f, -3f, 3.5f)
                curveToRelative(-0.65f, 0f, -1.26f, -0.24f, -1.75f, -0.66f)
                verticalLineToRelative(0.16f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.41f, 0.33f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(2.5f, 10.25f)
                curveToRelative(0.62f, 0f, 1.5f, -0.67f, 1.5f, -2f)
                reflectiveCurveToRelative(-0.88f, -2f, -1.5f, -2f)
                reflectiveCurveToRelative(-1.5f, 0.67f, -1.5f, 2f)
                reflectiveCurveToRelative(0.88f, 2f, 1.5f, 2f)
                close()
                moveToRelative(-8.6f, -4.56f)
                arcToRelative(2.8f, 2.8f, 0f, false, false, -1.07f, 0.23f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.67f, -1.34f)
                arcToRelative(4.26f, 4.26f, 0f, false, true, 1.69f, -0.4f)
                curveToRelative(0.62f, -0.02f, 1.34f, 0.08f, 1.98f, 0.4f)
                curveTo(9f, 8.54f, 9f, 9.95f, 9f, 10.46f)
                verticalLineToRelative(4.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.06f)
                curveToRelative(-0.87f, 0.53f, -1.89f, 0.85f, -2.94f, 0.57f)
                arcToRelative(2.61f, 2.61f, 0f, false, true, -0.73f, -4.75f)
                curveToRelative(0.78f, -0.52f, 1.7f, -0.66f, 2.53f, -0.61f)
                arcToRelative(6f, 6f, 0f, false, true, 1.1f, 0.16f)
                arcToRelative(0.97f, 0.97f, 0f, false, false, -0.55f, -0.76f)
                curveToRelative(-0.35f, -0.18f, -0.8f, -0.25f, -1.26f, -0.23f)
                close()
                moveTo(7.5f, 11.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -1.22f, -0.24f)
                curveToRelative(-0.63f, -0.03f, -1.2f, 0.09f, -1.62f, 0.36f)
                curveToRelative(-0.92f, 0.62f, -0.64f, 1.8f, 0.28f, 2.06f)
                curveToRelative(0.75f, 0.2f, 1.67f, -0.19f, 2.56f, -1f)
                verticalLineTo(11.5f)
                close()
            }
        }.build()
        return _TextCaseLowercase20!!
    }

@Suppress("ObjectPropertyName")
private var _TextCaseLowercase20: ImageVector? = null
