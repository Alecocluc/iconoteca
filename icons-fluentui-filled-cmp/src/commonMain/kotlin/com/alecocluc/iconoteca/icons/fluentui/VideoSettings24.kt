package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoSettings24: ImageVector
    get() {
        if (_VideoSettings24 != null) {
            return _VideoSettings24!!
        }
        _VideoSettings24 = ImageVector.Builder(
            name = "VideoSettings24",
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
                horizontalLineToRelative(6.5f)
                curveTo(13.55f, 4f, 15f, 5.46f, 15f, 7.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1.35f, -0.83f, 2.51f, -2f, 3f)
                verticalLineToRelative(-0.25f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -11f, -4.69f)
                verticalLineTo(7.25f)
                close()
                moveToRelative(17.26f, 9.44f)
                lineTo(16f, 14.44f)
                verticalLineTo(7.56f)
                lineToRelative(3.26f, -2.25f)
                curveToRelative(1.16f, -0.8f, 2.74f, 0.03f, 2.74f, 1.44f)
                verticalLineToRelative(8.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.74f, 1.44f)
                close()
                moveTo(3.28f, 13.98f)
                lineToRelative(-0.2f, -0.69f)
                curveToRelative(0.44f, -0.38f, 0.94f, -0.7f, 1.49f, -0.91f)
                lineToRelative(0.5f, 0.52f)
                arcToRelative(2f, 2f, 0f, false, false, 2.9f, 0f)
                lineToRelative(0.49f, -0.52f)
                curveToRelative(0.54f, 0.23f, 1.04f, 0.54f, 1.48f, 0.93f)
                lineToRelative(-0.19f, 0.63f)
                arcToRelative(2f, 2f, 0f, false, false, 1.45f, 2.5f)
                lineToRelative(0.54f, 0.14f)
                arcToRelative(5.72f, 5.72f, 0f, false, true, 0.01f, 1.8f)
                lineToRelative(-0.58f, 0.15f)
                arcToRelative(2f, 2f, 0f, false, false, -1.44f, 2.5f)
                lineToRelative(0.2f, 0.68f)
                curveToRelative(-0.45f, 0.38f, -0.95f, 0.7f, -1.49f, 0.91f)
                lineToRelative(-0.5f, -0.52f)
                arcToRelative(2f, 2f, 0f, false, false, -2.9f, 0f)
                lineToRelative(-0.5f, 0.52f)
                arcToRelative(5.28f, 5.28f, 0f, false, true, -1.47f, -0.92f)
                lineToRelative(0.18f, -0.64f)
                arcToRelative(2f, 2f, 0f, false, false, -1.45f, -2.5f)
                lineToRelative(-0.54f, -0.14f)
                arcToRelative(5.72f, 5.72f, 0f, false, true, 0f, -1.8f)
                lineToRelative(0.58f, -0.15f)
                arcToRelative(2f, 2f, 0f, false, false, 1.44f, -2.5f)
                close()
                moveTo(6.5f, 19f)
                curveToRelative(0.8f, 0f, 1.45f, -0.67f, 1.45f, -1.5f)
                reflectiveCurveTo(7.3f, 16f, 6.5f, 16f)
                curveToRelative(-0.8f, 0f, -1.45f, 0.67f, -1.45f, 1.5f)
                reflectiveCurveTo(5.7f, 19f, 6.5f, 19f)
                close()
            }
        }.build()
        return _VideoSettings24!!
    }

@Suppress("ObjectPropertyName")
private var _VideoSettings24: ImageVector? = null
