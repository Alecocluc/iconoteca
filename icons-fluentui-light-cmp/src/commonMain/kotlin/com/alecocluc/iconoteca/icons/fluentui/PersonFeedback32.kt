package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.PersonFeedback32: ImageVector
    get() {
        if (_PersonFeedback32 != null) {
            return _PersonFeedback32!!
        }
        _PersonFeedback32 = ImageVector.Builder(
            name = "PersonFeedback32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                verticalLineToRelative(1.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.6f, 1.02f)
                lineTo(23.95f, 13f)
                horizontalLineTo(27f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineToRelative(-8f)
                close()
                moveToRelative(-2f, 3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-3.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.37f, 0.16f)
                lineToRelative(-2.5f, 2.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.86f, -0.34f)
                verticalLineTo(12.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(19f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                close()
                moveToRelative(-6.5f, 4f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(-5f, 4f)
                arcToRelative(5f, 5f, 0f, true, true, 10f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, -10f, 0f)
                close()
                moveTo(2f, 23f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(11f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.6f, -0.28f, 2.22f, -1.49f, 3.7f)
                curveToRelative(-1.23f, 1.5f, -3.38f, 2.8f, -7.01f, 2.8f)
                reflectiveCurveToRelative(-5.78f, -1.3f, -7.01f, -2.8f)
                arcTo(6.45f, 6.45f, 0f, false, true, 2f, 23.5f)
                verticalLineTo(23f)
                close()
                moveToRelative(3f, -2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.4f, 0.22f, 1.78f, 1.26f, 3.06f)
                curveTo(5.28f, 27.8f, 7.13f, 29f, 10.5f, 29f)
                reflectiveCurveToRelative(5.22f, -1.2f, 6.24f, -2.44f)
                arcTo(5.5f, 5.5f, 0f, false, false, 18f, 23.5f)
                verticalLineTo(23f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _PersonFeedback32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonFeedback32: ImageVector? = null
