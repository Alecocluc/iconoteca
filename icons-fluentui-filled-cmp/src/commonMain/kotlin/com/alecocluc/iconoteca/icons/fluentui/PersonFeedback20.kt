package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonFeedback20: ImageVector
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
            }
        }.build()
        return _PersonFeedback20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonFeedback20: ImageVector? = null
