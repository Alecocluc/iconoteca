package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonFeedback20: ImageVector
    get() {
        if (_PersonFeedback20 != null) {
            return _PersonFeedback20!!
        }
        _PersonFeedback20 = ImageVector.Builder(
            name = "PersonFeedback20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 12f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.97f, -1.86f, 4f, -5f, 4f)
                curveToRelative(-3.14f, 0f, -5f, -2.03f, -5f, -4f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(0f, 1f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.44f, 1.43f, 3f, 4f, 3f)
                curveToRelative(2.57f, 0f, 4f, -1.56f, 4f, -3f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveTo(7f, 5.5f)
                arcTo(2.75f, 2.75f, 0f, true, true, 7f, 11f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
                moveTo(16f, 2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 1.85f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -1.85f, 2f)
                horizontalLineTo(14.5f)
                lineToRelative(-1.2f, 1.6f)
                arcToRelative(1f, 1f, 0f, false, true, -1.78f, -0.38f)
                lineToRelative(-0.01f, -0.1f)
                verticalLineTo(9f)
                lineToRelative(-0.01f, -1.07f)
                lineToRelative(-0.08f, -0.01f)
                arcToRelative(2f, 2f, 0f, false, true, -1.4f, -1.6f)
                lineToRelative(-0.01f, -0.17f)
                lineTo(10f, 6f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, 1.85f, -2f)
                horizontalLineTo(16f)
                close()
                moveTo(7f, 6.5f)
                arcTo(1.75f, 1.75f, 0f, true, false, 7f, 10f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, -3.5f)
                close()
                moveTo(16f, 3f)
                horizontalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 0.88f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, 0.88f, 1f)
                horizontalLineToRelative(0.62f)
                verticalLineToRelative(2f)
                lineTo(14f, 7f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -0.88f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -0.88f, -1f)
                horizontalLineTo(16f)
                close()
            }
        }.build()
        return _PersonFeedback20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonFeedback20: ImageVector? = null
