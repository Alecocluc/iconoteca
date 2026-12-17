package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MentionArrowDown20: ImageVector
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
                curveToRelative(0.46f, 0.23f, 0.96f, 0.4f, 1.48f, 0.5f)
                verticalLineTo(11f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 8.44f, 6.2f)
                curveToRelative(0.3f, -0.09f, 0.63f, -0.03f, 0.85f, 0.2f)
                curveToRelative(0.38f, 0.37f, 0.27f, 1.01f, -0.23f, 1.18f)
                arcToRelative(8f, 8f, 0f, false, true, -10.53f, -8.17f)
                close()
                moveTo(11f, 3f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                curveToRelative(0f, 2.48f, -1.49f, 4f, -3.25f, 4f)
                arcToRelative(3.03f, 3.03f, 0f, false, true, -2.56f, -1.44f)
                arcTo(3.3f, 3.3f, 0f, false, true, 10.5f, 15f)
                curveTo(8.45f, 15f, 7f, 13.09f, 7f, 11f)
                verticalLineToRelative(-0.21f)
                curveToRelative(0.6f, -0.17f, 1.17f, -0.44f, 1.67f, -0.8f)
                curveToRelative(-0.11f, 0.3f, -0.17f, 0.64f, -0.17f, 1.01f)
                curveToRelative(0f, 1.5f, 1f, 2.5f, 2f, 2.5f)
                reflectiveCurveToRelative(2f, -1f, 2f, -2.5f)
                reflectiveCurveToRelative(-1f, -2.5f, -2f, -2.5f)
                curveToRelative(-0.15f, 0f, -0.3f, 0.02f, -0.43f, 0.06f)
                curveToRelative(0.31f, -0.47f, 0.56f, -0.99f, 0.72f, -1.55f)
                curveToRelative(0.65f, 0.06f, 1.23f, 0.31f, 1.71f, 0.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0.04f)
                verticalLineTo(11f)
                curveToRelative(0f, 1.86f, 1.01f, 2.5f, 1.75f, 2.5f)
                reflectiveCurveToRelative(1.75f, -0.64f, 1.75f, -2.5f)
                arcTo(6.5f, 6.5f, 0f, false, false, 11f, 4.5f)
                horizontalLineToRelative(-0.1f)
                arcToRelative(5.46f, 5.46f, 0f, false, false, -0.49f, -1.48f)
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
