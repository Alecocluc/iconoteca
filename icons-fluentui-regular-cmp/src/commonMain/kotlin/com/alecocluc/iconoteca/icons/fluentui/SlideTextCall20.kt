package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SlideTextCall20: ImageVector
    get() {
        if (_SlideTextCall20 != null) {
            return _SlideTextCall20!!
        }
        _SlideTextCall20 = ImageVector.Builder(
            name = "SlideTextCall20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(-0.5f, 3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(4.5f, 4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 6.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 16f)
                horizontalLineToRelative(6.57f)
                arcToRelative(2.19f, 2.19f, 0f, false, true, -0.02f, -1f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 13.5f)
                verticalLineToRelative(-7f)
                curveTo(3f, 5.67f, 3.67f, 5f, 4.5f, 5f)
                horizontalLineToRelative(11f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(7f)
                curveToRelative(0.33f, -0.01f, 0.68f, 0.05f, 1f, 0.18f)
                verticalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 4f)
                horizontalLineToRelative(-11f)
                close()
                moveToRelative(11.08f, 5.58f)
                lineToRelative(0.29f, -0.75f)
                arcToRelative(1.32f, 1.32f, 0f, false, true, 1.74f, -0.73f)
                lineToRelative(0.39f, 0.17f)
                curveToRelative(0.47f, 0.2f, 0.86f, 0.57f, 0.94f, 1.06f)
                curveToRelative(0.46f, 2.73f, -1.9f, 6.6f, -4.63f, 7.59f)
                arcToRelative(1.6f, 1.6f, 0f, false, true, -1.44f, -0.25f)
                lineToRelative(-0.35f, -0.23f)
                curveToRelative(-0.6f, -0.41f, -0.7f, -1.24f, -0.2f, -1.79f)
                lineToRelative(0.54f, -0.6f)
                curveToRelative(0.26f, -0.3f, 0.66f, -0.42f, 1.04f, -0.33f)
                lineToRelative(1.22f, 0.29f)
                curveToRelative(0.97f, -0.6f, 1.5f, -1.46f, 1.56f, -2.56f)
                lineToRelative(-0.88f, -0.86f)
                arcToRelative(0.94f, 0.94f, 0f, false, true, -0.22f, -1f)
                close()
            }
        }.build()
        return _SlideTextCall20!!
    }

@Suppress("ObjectPropertyName")
private var _SlideTextCall20: ImageVector? = null
