package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SubtractCircleArrowForward16: ImageVector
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
                moveTo(1f, 8f)
                arcToRelative(7f, 7f, 0f, false, true, 13.96f, -0.78f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, -7.23f, 0.28f)
                horizontalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.89f)
                arcToRelative(5.47f, 5.47f, 0f, false, false, 0.33f, 6.46f)
                arcTo(7f, 7f, 0f, false, true, 1f, 8f)
                close()
                moveToRelative(10.5f, 8f)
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
