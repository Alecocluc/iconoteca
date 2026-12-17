package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PhoneKey20: ImageVector
    get() {
        if (_PhoneKey20 != null) {
            return _PhoneKey20!!
        }
        _PhoneKey20 = ImageVector.Builder(
            name = "PhoneKey20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 2f)
                curveTo(5.67f, 2f, 5f, 2.67f, 5f, 3.5f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(9f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.41f, 0.16f, -0.78f, 0.44f, -1.06f)
                lineToRelative(0.94f, -0.94f)
                horizontalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2f)
                curveToRelative(0.1f, 0f, 0.2f, 0.03f, 0.29f, 0.1f)
                lineToRelative(0.73f, -0.74f)
                arcToRelative(3.72f, 3.72f, 0f, false, true, 0.31f, -1.98f)
                arcTo(4.1f, 4.1f, 0f, false, true, 15f, 9.13f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(4f, 17f)
                arcToRelative(0.48f, 0.48f, 0f, false, true, -0.35f, -0.15f)
                arcToRelative(0.48f, 0.48f, 0f, false, true, -0.15f, -0.35f)
                verticalLineTo(17f)
                curveToRelative(0f, -0.14f, 0.05f, -0.25f, 0.15f, -0.35f)
                lineToRelative(2.94f, -2.94f)
                arcToRelative(3.74f, 3.74f, 0f, false, true, -0.09f, -0.77f)
                curveToRelative(0f, -0.4f, 0.08f, -0.79f, 0.24f, -1.14f)
                arcToRelative(3.1f, 3.1f, 0f, false, true, 1.61f, -1.57f)
                arcToRelative(2.94f, 2.94f, 0f, false, true, 3.27f, 0.64f)
                arcTo(3f, 3f, 0f, false, true, 15f, 15.84f)
                verticalLineTo(16.52f)
                arcToRelative(0.65f, 0.65f, 0f, false, true, -0.08f, 0.24f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.15f, 0.17f)
                arcToRelative(0.46f, 0.46f, 0f, false, true, -0.27f, 0.07f)
                horizontalLineTo(14f)
                curveToRelative(0f, 0.24f, 0f, 0.43f, -0.02f, 0.56f)
                arcToRelative(0.46f, 0.46f, 0f, false, true, -0.11f, 0.3f)
                arcToRelative(0.47f, 0.47f, 0f, false, true, -0.3f, 0.12f)
                lineTo(13f, 18f)
                verticalLineToRelative(0.27f)
                curveToRelative(0f, 0.08f, 0f, 0.17f, -0.02f, 0.25f)
                arcToRelative(0.86f, 0.86f, 0f, false, true, -0.06f, 0.24f)
                arcToRelative(0.37f, 0.37f, 0f, false, true, -0.15f, 0.17f)
                arcToRelative(0.57f, 0.57f, 0f, false, true, -0.27f, 0.07f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(7f, -6.75f)
                curveToRelative(0f, -0.2f, -0.07f, -0.39f, -0.22f, -0.53f)
                arcToRelative(0.72f, 0.72f, 0f, false, false, -0.53f, -0.22f)
                curveToRelative(-0.2f, 0f, -0.39f, 0.07f, -0.53f, 0.22f)
                arcToRelative(0.72f, 0.72f, 0f, false, false, -0.22f, 0.53f)
                curveToRelative(0f, 0.2f, 0.07f, 0.39f, 0.22f, 0.53f)
                curveToRelative(0.14f, 0.15f, 0.32f, 0.22f, 0.53f, 0.22f)
                curveToRelative(0.2f, 0f, 0.39f, -0.07f, 0.53f, -0.22f)
                arcToRelative(0.72f, 0.72f, 0f, false, false, 0.22f, -0.53f)
                close()
            }
        }.build()
        return _PhoneKey20!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneKey20: ImageVector? = null
