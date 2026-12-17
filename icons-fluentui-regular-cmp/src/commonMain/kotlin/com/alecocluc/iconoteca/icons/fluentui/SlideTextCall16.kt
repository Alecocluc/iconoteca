package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SlideTextCall16: ImageVector
    get() {
        if (_SlideTextCall16 != null) {
            return _SlideTextCall16!!
        }
        _SlideTextCall16 = ImageVector.Builder(
            name = "SlideTextCall16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(4f, 7.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(4.5f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
                moveTo(3f, 3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(5.07f)
                arcToRelative(2.19f, 2.19f, 0f, false, true, -0.02f, -1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, true, 0.43f, 0.1f)
                curveToRelative(0.44f, -0.13f, 0.9f, -0.14f, 1.36f, 0f)
                arcTo(2f, 2f, 0f, false, false, 13f, 3f)
                horizontalLineTo(3f)
                close()
                moveToRelative(9.58f, 3.58f)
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
        return _SlideTextCall16!!
    }

@Suppress("ObjectPropertyName")
private var _SlideTextCall16: ImageVector? = null
