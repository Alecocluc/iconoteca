package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonFeedback16: ImageVector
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
                moveTo(9.5f, 1f)
                curveTo(8.67f, 1f, 8f, 1.67f, 8f, 2.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.65f, 0.42f, 1.2f, 1f, 1.41f)
                verticalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.82f, 0.38f)
                lineTo(11.48f, 6f)
                horizontalLineToRelative(2.02f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-4f)
                close()
                moveTo(9f, 2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-2.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.32f, 0.12f)
                lineToRelative(-0.98f, 0.81f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-2f)
                close()
                moveTo(3f, 6f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveToRelative(2f, -1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveTo(2.5f, 9f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                curveToRelative(0f, 1.12f, -0.46f, 2.01f, -1.21f, 2.61f)
                curveToRelative(-0.74f, 0.6f, -1.74f, 0.89f, -2.79f, 0.89f)
                arcToRelative(4.43f, 4.43f, 0f, false, true, -2.79f, -0.89f)
                arcTo(3.25f, 3.25f, 0f, false, true, 1f, 10.5f)
                curveTo(1f, 9.67f, 1.67f, 9f, 2.5f, 9f)
                close()
                moveToRelative(5f, 1f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                curveToRelative(0f, 0.82f, 0.32f, 1.42f, 0.84f, 1.83f)
                curveToRelative(0.52f, 0.43f, 1.28f, 0.67f, 2.16f, 0.67f)
                curveToRelative(0.88f, 0f, 1.64f, -0.24f, 2.16f, -0.67f)
                curveToRelative(0.52f, -0.4f, 0.84f, -1.01f, 0.84f, -1.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _PersonFeedback16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonFeedback16: ImageVector? = null
