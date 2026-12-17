package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudFlow20: ImageVector
    get() {
        if (_CloudFlow20 != null) {
            return _CloudFlow20!!
        }
        _CloudFlow20 = ImageVector.Builder(
            name = "CloudFlow20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                curveToRelative(2.82f, 0f, 4.41f, 1.92f, 4.65f, 4.25f)
                horizontalLineToRelative(0.07f)
                arcTo(3.33f, 3.33f, 0f, false, true, 18f, 9.76f)
                arcToRelative(3f, 3f, 0f, false, false, -1.04f, -0.6f)
                arcToRelative(2.3f, 2.3f, 0f, false, false, -2.24f, -1.91f)
                horizontalLineToRelative(-0.07f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.9f)
                curveTo(13.45f, 4.32f, 12.11f, 3f, 10f, 3f)
                reflectiveCurveTo(6.55f, 4.32f, 6.35f, 6.35f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 0.9f)
                horizontalLineToRelative(-0.07f)
                arcTo(2.33f, 2.33f, 0f, false, false, 3f, 9.62f)
                arcTo(2.33f, 2.33f, 0f, false, false, 5.28f, 12f)
                horizontalLineToRelative(5.94f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.37f, 0.7f)
                lineToRelative(-0.1f, 0.3f)
                horizontalLineTo(5.28f)
                arcTo(3.33f, 3.33f, 0f, false, true, 2f, 9.62f)
                curveToRelative(0f, -1.8f, 1.37f, -3.27f, 3.1f, -3.37f)
                horizontalLineToRelative(0.25f)
                curveTo(5.6f, 3.9f, 7.18f, 2f, 10f, 2f)
                close()
                moveToRelative(6.93f, 8.23f)
                arcTo(2.01f, 2.01f, 0f, false, true, 18f, 12f)
                arcToRelative(2f, 2f, 0f, false, true, -3.73f, 1f)
                horizontalLineToRelative(-1.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, 0.34f)
                lineToRelative(-0.55f, 1.63f)
                arcTo(1.5f, 1.5f, 0f, false, true, 10.78f, 16f)
                horizontalLineTo(10f)
                arcToRelative(2f, 2f, 0f, true, true, -0.27f, -1f)
                horizontalLineToRelative(1.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.47f, -0.34f)
                lineToRelative(0.55f, -1.63f)
                arcToRelative(1.94f, 1.94f, 0f, false, true, 0.1f, -0.22f)
                curveToRelative(0.25f, -0.5f, 0.76f, -0.81f, 1.32f, -0.81f)
                horizontalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, true, 2.93f, -1.77f)
                close()
                moveToRelative(-0.44f, 0.9f)
                arcToRelative(1f, 1f, 0f, false, false, -1.49f, 0.86f)
                verticalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0.01f)
                verticalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, false, -0.51f, -0.87f)
                close()
                moveTo(9f, 16f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
            }
        }.build()
        return _CloudFlow20!!
    }

@Suppress("ObjectPropertyName")
private var _CloudFlow20: ImageVector? = null
