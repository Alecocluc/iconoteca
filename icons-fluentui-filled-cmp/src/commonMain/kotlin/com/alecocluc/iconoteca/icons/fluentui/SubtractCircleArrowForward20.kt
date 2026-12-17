package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SubtractCircleArrowForward20: ImageVector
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
                moveTo(16.98f, 9.59f)
                lineTo(17f, 9f)
                arcToRelative(8f, 8f, 0f, true, false, -7.41f, 7.98f)
                arcTo(5.48f, 5.48f, 0f, false, true, 12.2f, 9.5f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.45f, 0.72f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 4.03f, 0.37f)
                close()
                moveTo(10f, 14.5f)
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
