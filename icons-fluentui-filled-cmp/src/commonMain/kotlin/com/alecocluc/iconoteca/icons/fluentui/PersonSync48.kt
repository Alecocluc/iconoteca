package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonSync48: ImageVector
    get() {
        if (_PersonSync48 != null) {
            return _PersonSync48!!
        }
        _PersonSync48 = ImageVector.Builder(
            name = "PersonSync48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 4f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                close()
                moveTo(10.25f, 28f)
                arcTo(4.25f, 4.25f, 0f, false, false, 6f, 32.25f)
                verticalLineTo(33f)
                curveToRelative(0f, 3.76f, 1.94f, 6.57f, 4.92f, 8.38f)
                curveTo(13.85f, 43.16f, 17.79f, 44f, 22f, 44f)
                curveToRelative(1.17f, 0f, 2.32f, -0.06f, 3.43f, -0.2f)
                arcTo(12.95f, 12.95f, 0f, false, true, 24.04f, 28f)
                horizontalLineTo(10.25f)
                close()
                moveTo(24f, 35f)
                arcToRelative(11f, 11f, 0f, true, false, 22f, 0f)
                arcToRelative(11f, 11f, 0f, false, false, -22f, 0f)
                close()
                moveToRelative(8.65f, -7.1f)
                arcTo(7f, 7f, 0f, false, true, 40f, 29.6f)
                verticalLineTo(29f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(0.57f)
                arcToRelative(5f, 5f, 0f, false, false, -7.1f, -0.04f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.41f)
                arcToRelative(7f, 7f, 0f, false, true, 2.6f, -1.64f)
                close()
                moveToRelative(4.7f, 14.2f)
                arcTo(7f, 7f, 0f, false, true, 30f, 40.4f)
                verticalLineToRelative(0.6f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-0.57f)
                arcToRelative(5f, 5f, 0f, false, false, 7.1f, 0.04f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 1.41f)
                arcToRelative(7f, 7f, 0f, false, true, -2.6f, 1.64f)
                close()
            }
        }.build()
        return _PersonSync48!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSync48: ImageVector? = null
