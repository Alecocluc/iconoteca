package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonBoard20: ImageVector
    get() {
        if (_PersonBoard20 != null) {
            return _PersonBoard20!!
        }
        _PersonBoard20 = ImageVector.Builder(
            name = "PersonBoard20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 8.5f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
                moveTo(6.5f, 9f)
                curveTo(5.67f, 9f, 5f, 9.67f, 5f, 10.5f)
                curveToRelative(0f, 0.33f, 0.04f, 1.05f, 0.62f, 1.68f)
                curveToRelative(0.59f, 0.63f, 1.63f, 1.07f, 3.38f, 1.07f)
                reflectiveCurveToRelative(2.79f, -0.43f, 3.37f, -1.06f)
                arcTo(2.4f, 2.4f, 0f, false, false, 13f, 10.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(6f, 10.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                curveToRelative(0f, 0.25f, -0.03f, 0.66f, -0.36f, 1f)
                curveToRelative(-0.32f, 0.35f, -1.04f, 0.75f, -2.64f, 0.75f)
                reflectiveCurveToRelative(-2.32f, -0.4f, -2.64f, -0.75f)
                arcToRelative(1.41f, 1.41f, 0f, false, true, -0.36f, -1f)
                close()
                moveTo(3f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                close()
                moveToRelative(3f, -2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(2f, 13f)
                arcToRelative(3f, 3f, 0f, false, true, -2.24f, -1f)
                horizontalLineToRelative(6.74f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineTo(5.76f)
                arcTo(3f, 3f, 0f, false, true, 17f, 8f)
                verticalLineToRelative(4.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _PersonBoard20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonBoard20: ImageVector? = null
