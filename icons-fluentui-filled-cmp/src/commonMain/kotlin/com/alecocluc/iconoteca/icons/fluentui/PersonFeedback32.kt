package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonFeedback32: ImageVector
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
                moveTo(19.95f, 15.89f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.65f, -0.37f)
                lineTo(23.94f, 13f)
                horizontalLineTo(27f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineToRelative(-8f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(4.99f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.63f, 0.37f, 1.17f, 0.95f, 1.4f)
                close()
                moveTo(10.5f, 18f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, -10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, 10f)
                close()
                moveToRelative(0f, 11.99f)
                curveToRelative(-2.9f, 0f, -5.12f, -0.8f, -6.62f, -2.37f)
                arcTo(7.1f, 7.1f, 0f, false, true, 2f, 22.78f)
                verticalLineToRelative(-0.01f)
                arcTo(2.8f, 2.8f, 0f, false, true, 4.82f, 20f)
                horizontalLineToRelative(11.36f)
                arcTo(2.82f, 2.82f, 0f, false, true, 19f, 22.82f)
                curveToRelative(0f, 0.19f, 0.06f, 2.78f, -1.88f, 4.81f)
                curveTo(15.62f, 29.2f, 13.4f, 30f, 10.5f, 30f)
                verticalLineToRelative(-0.01f)
                close()
            }
        }.build()
        return _PersonFeedback32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonFeedback32: ImageVector? = null
