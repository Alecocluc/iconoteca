package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SlideSettings24: ImageVector
    get() {
        if (_SlideSettings24 != null) {
            return _SlideSettings24!!
        }
        _SlideSettings24 = ImageVector.Builder(
            name = "SlideSettings24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 7.25f)
                curveTo(2f, 5.45f, 3.46f, 4f, 5.25f, 4f)
                horizontalLineToRelative(13.5f)
                curveTo(20.55f, 4f, 22f, 5.46f, 22f, 7.25f)
                verticalLineToRelative(5.56f)
                arcToRelative(6.52f, 6.52f, 0f, false, false, -1.5f, -1.08f)
                verticalLineTo(7.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(5.83f)
                curveToRelative(0.08f, 0.52f, 0.22f, 1.03f, 0.42f, 1.5f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 16.75f)
                verticalLineToRelative(-9.5f)
                close()
                moveToRelative(12.28f, 6.73f)
                arcToRelative(2f, 2f, 0f, false, true, -1.44f, 2.5f)
                lineToRelative(-0.59f, 0.14f)
                arcToRelative(5.73f, 5.73f, 0f, false, false, 0f, 1.8f)
                lineToRelative(0.55f, 0.13f)
                arcToRelative(2f, 2f, 0f, false, true, 1.45f, 2.51f)
                lineToRelative(-0.19f, 0.64f)
                curveToRelative(0.44f, 0.38f, 0.94f, 0.7f, 1.49f, 0.92f)
                lineToRelative(0.49f, -0.52f)
                arcToRelative(2f, 2f, 0f, false, true, 2.9f, 0f)
                lineToRelative(0.5f, 0.52f)
                arcToRelative(5.28f, 5.28f, 0f, false, false, 1.48f, -0.91f)
                lineToRelative(-0.2f, -0.69f)
                arcToRelative(2f, 2f, 0f, false, true, 1.44f, -2.5f)
                lineToRelative(0.59f, -0.14f)
                arcToRelative(5.72f, 5.72f, 0f, false, false, 0f, -1.8f)
                lineToRelative(-0.55f, -0.13f)
                arcToRelative(2f, 2f, 0f, false, true, -1.45f, -2.51f)
                lineToRelative(0.19f, -0.63f)
                curveToRelative(-0.44f, -0.39f, -0.94f, -0.7f, -1.49f, -0.93f)
                lineToRelative(-0.49f, 0.52f)
                arcToRelative(2f, 2f, 0f, false, true, -2.9f, 0f)
                lineToRelative(-0.5f, -0.52f)
                curveToRelative(-0.54f, 0.22f, -1.04f, 0.53f, -1.48f, 0.9f)
                lineToRelative(0.2f, 0.7f)
                close()
                moveTo(17.5f, 19f)
                curveToRelative(-0.8f, 0f, -1.45f, -0.67f, -1.45f, -1.5f)
                reflectiveCurveTo(16.7f, 16f, 17.5f, 16f)
                curveToRelative(0.8f, 0f, 1.45f, 0.67f, 1.45f, 1.5f)
                reflectiveCurveTo(18.3f, 19f, 17.5f, 19f)
                close()
            }
        }.build()
        return _SlideSettings24!!
    }

@Suppress("ObjectPropertyName")
private var _SlideSettings24: ImageVector? = null
