package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SubtractCircleArrowForward20: ImageVector
    get() {
        if (_SubtractCircleArrowForward20 != null) {
            return _SubtractCircleArrowForward20!!
        }
        _SubtractCircleArrowForward20 = ImageVector.Builder(
            name = "SubtractCircleArrowForward20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6.7f)
                curveToRelative(0.24f, -0.11f, 0.5f, -0.2f, 0.75f, -0.28f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.45f, -0.72f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(10.5f, 0.7f)
                verticalLineTo(9f)
                arcToRelative(7f, 7f, 0f, true, false, -6.8f, 7f)
                curveToRelative(0.1f, 0.34f, 0.23f, 0.67f, 0.39f, 0.98f)
                lineTo(9f, 17f)
                arcToRelative(8f, 8f, 0f, true, true, 7.98f, -7.41f)
                arcTo(5.46f, 5.46f, 0f, false, false, 16f, 9.2f)
                close()
                moveToRelative(-6f, 5.3f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, 0f)
                close()
                moveToRelative(5.4f, -2.6f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(1.75f, 1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.7f)
                lineTo(16.1f, 16.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(0.9f, -0.9f)
                horizontalLineToRelative(-1.55f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-0.25f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.75f, -2.75f)
                horizontalLineToRelative(1.54f)
                lineToRelative(-0.9f, -0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _SubtractCircleArrowForward20!!
    }

@Suppress("ObjectPropertyName")
private var _SubtractCircleArrowForward20: ImageVector? = null
