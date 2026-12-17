package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonFeedback16: ImageVector
    get() {
        if (_PersonFeedback16 != null) {
            return _PersonFeedback16!!
        }
        _PersonFeedback16 = ImageVector.Builder(
            name = "PersonFeedback16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 1.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                verticalLineTo(7f)
                lineToRelative(1.8f, -1.5f)
                horizontalLineToRelative(2.2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-4f)
                close()
                moveTo(5f, 4f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(2.5f, 5f)
                horizontalLineToRelative(-5f)
                curveTo(1.67f, 9f, 1f, 9.67f, 1f, 10.5f)
                curveToRelative(0f, 1.12f, 0.46f, 2.01f, 1.21f, 2.61f)
                curveToRelative(0.74f, 0.6f, 1.74f, 0.89f, 2.79f, 0.89f)
                reflectiveCurveToRelative(2.05f, -0.29f, 2.79f, -0.89f)
                curveToRelative(0.75f, -0.6f, 1.21f, -1.5f, 1.21f, -2.61f)
                curveTo(9f, 9.67f, 8.33f, 9f, 7.5f, 9f)
                close()
            }
        }.build()
        return _PersonFeedback16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonFeedback16: ImageVector? = null
