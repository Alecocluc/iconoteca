package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MentionArrowDown20: ImageVector
    get() {
        if (_MentionArrowDown20 != null) {
            return _MentionArrowDown20!!
        }
        _MentionArrowDown20 = ImageVector.Builder(
            name = "MentionArrowDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.02f, 10.41f)
                curveToRelative(0.31f, 0.16f, 0.64f, 0.29f, 0.98f, 0.38f)
                verticalLineTo(11f)
                arcToRelative(7f, 7f, 0f, false, false, 9.29f, 6.61f)
                curveToRelative(0.2f, -0.06f, 0.41f, -0.02f, 0.56f, 0.13f)
                curveToRelative(0.25f, 0.25f, 0.17f, 0.67f, -0.16f, 0.8f)
                arcTo(8f, 8f, 0f, false, true, 3.03f, 10.4f)
                close()
                moveTo(11f, 3f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                curveToRelative(0f, 2.5f, -1.38f, 4f, -3f, 4f)
                curveToRelative(-1.07f, 0f, -2.04f, -0.66f, -2.57f, -1.82f)
                arcTo(3.39f, 3.39f, 0f, false, true, 10.5f, 15f)
                curveToRelative(-2f, 0f, -3.5f, -1.87f, -3.5f, -4f)
                verticalLineToRelative(-0.21f)
                curveToRelative(0.37f, -0.1f, 0.72f, -0.25f, 1.05f, -0.42f)
                curveToRelative(-0.03f, 0.2f, -0.05f, 0.41f, -0.05f, 0.63f)
                curveToRelative(0f, 1.73f, 1.19f, 3f, 2.5f, 3f)
                reflectiveCurveToRelative(2.5f, -1.27f, 2.5f, -3f)
                reflectiveCurveToRelative(-1.19f, -3f, -2.5f, -3f)
                horizontalLineToRelative(-0.1f)
                curveToRelative(0.16f, -0.3f, 0.29f, -0.64f, 0.39f, -0.99f)
                arcTo(3.3f, 3.3f, 0f, false, true, 13f, 8.2f)
                verticalLineToRelative(-0.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(11f)
                lineToRelative(0.01f, 0.39f)
                curveToRelative(0.13f, 1.87f, 1.17f, 2.6f, 1.99f, 2.6f)
                curveToRelative(0.88f, 0f, 2f, -0.83f, 2f, -2.99f)
                arcToRelative(7f, 7f, 0f, false, false, -7f, -7f)
                horizontalLineToRelative(-0.2f)
                curveToRelative(-0.1f, -0.34f, -0.23f, -0.67f, -0.39f, -0.98f)
                lineTo(11f, 3f)
                close()
                moveTo(5.5f, 1f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2.8f)
                lineTo(3.85f, 5.14f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                arcTo(0.5f, 0.5f, 0f, false, false, 5.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.15f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineTo(6f, 6.29f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _MentionArrowDown20!!
    }

@Suppress("ObjectPropertyName")
private var _MentionArrowDown20: ImageVector? = null
