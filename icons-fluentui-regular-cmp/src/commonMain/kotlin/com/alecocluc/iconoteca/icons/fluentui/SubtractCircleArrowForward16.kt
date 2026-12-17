package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SubtractCircleArrowForward16: ImageVector
    get() {
        if (_SubtractCircleArrowForward16 != null) {
            return _SubtractCircleArrowForward16!!
        }
        _SubtractCircleArrowForward16 = ImageVector.Builder(
            name = "SubtractCircleArrowForward16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8f)
                arcToRelative(6f, 6f, 0f, false, true, 11.81f, -1.5f)
                curveToRelative(0.41f, 0.2f, 0.8f, 0.44f, 1.15f, 0.72f)
                arcToRelative(7f, 7f, 0f, true, false, -7.74f, 7.74f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -0.71f, -1.15f)
                arcTo(6f, 6f, 0f, false, true, 2f, 8f)
                close()
                moveToRelative(3f, -0.5f)
                horizontalLineToRelative(2.73f)
                curveToRelative(-0.32f, 0.3f, -0.6f, 0.63f, -0.84f, 1f)
                horizontalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(6.5f, 8.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 9f)
                close()
                moveToRelative(0.9f, -6.4f)
                lineToRelative(0.9f, 0.9f)
                horizontalLineToRelative(-1.55f)
                arcTo(2.75f, 2.75f, 0f, false, false, 9f, 13.25f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(1.54f)
                lineToRelative(-0.9f, 0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.71f, 0.7f)
                lineToRelative(1.76f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineTo(13.1f, 8.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                close()
            }
        }.build()
        return _SubtractCircleArrowForward16!!
    }

@Suppress("ObjectPropertyName")
private var _SubtractCircleArrowForward16: ImageVector? = null
