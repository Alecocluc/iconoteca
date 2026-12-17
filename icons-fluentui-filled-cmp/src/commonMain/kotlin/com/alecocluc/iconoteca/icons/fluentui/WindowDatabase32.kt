package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WindowDatabase32: ImageVector
    get() {
        if (_WindowDatabase32 != null) {
            return _WindowDatabase32!!
        }
        _WindowDatabase32 = ImageVector.Builder(
            name = "WindowDatabase32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(6.65f)
                curveToRelative(-0.6f, -0.28f, -1.28f, -0.5f, -2f, -0.69f)
                verticalLineTo(11f)
                horizontalLineTo(5f)
                verticalLineToRelative(13.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 27f)
                horizontalLineTo(14f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.3f, 0.04f, 0.64f, 0.15f, 1f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                close()
                moveToRelative(25.5f, 12.36f)
                curveToRelative(-0.55f, 0.3f, -1.23f, 0.55f, -2f, 0.74f)
                curveToRelative(-1.03f, 0.25f, -2.23f, 0.4f, -3.5f, 0.4f)
                curveToRelative(-3.87f, 0f, -7f, -1.34f, -7f, -3f)
                reflectiveCurveToRelative(3.13f, -3f, 7f, -3f)
                curveToRelative(1.27f, 0f, 2.47f, 0.15f, 3.5f, 0.4f)
                curveToRelative(0.77f, 0.2f, 1.45f, 0.45f, 2f, 0.74f)
                curveToRelative(0.94f, 0.51f, 1.5f, 1.16f, 1.5f, 1.86f)
                curveToRelative(0f, 0.7f, -0.56f, 1.35f, -1.5f, 1.86f)
                close()
                moveTo(16.94f, 29.5f)
                curveToRelative(-0.6f, -0.44f, -0.94f, -0.95f, -0.94f, -1.5f)
                verticalLineToRelative(-7.33f)
                curveToRelative(0.44f, 0.33f, 0.94f, 0.6f, 1.46f, 0.83f)
                arcToRelative(16.51f, 16.51f, 0f, false, false, 9.04f, 0.64f)
                curveToRelative(0.73f, -0.16f, 1.4f, -0.37f, 2f, -0.62f)
                lineToRelative(0.04f, -0.02f)
                curveToRelative(0.52f, -0.22f, 1.02f, -0.5f, 1.46f, -0.83f)
                verticalLineTo(28f)
                curveToRelative(0f, 1.66f, -3.13f, 3f, -7f, 3f)
                curveToRelative(-2.6f, 0f, -4.85f, -0.6f, -6.06f, -1.5f)
                close()
            }
        }.build()
        return _WindowDatabase32!!
    }

@Suppress("ObjectPropertyName")
private var _WindowDatabase32: ImageVector? = null
