package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoPersonPulse16: ImageVector
    get() {
        if (_VideoPersonPulse16 != null) {
            return _VideoPersonPulse16!!
        }
        _VideoPersonPulse16 = ImageVector.Builder(
            name = "VideoPersonPulse16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 5f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveTo(1.75f, 1f)
                curveTo(0.78f, 1f, 0f, 1.78f, 0f, 2.75f)
                verticalLineToRelative(6.5f)
                curveTo(0f, 10.22f, 0.78f, 11f, 1.75f, 11f)
                horizontalLineToRelative(4.27f)
                curveToRelative(0.1f, -1.13f, 0.55f, -2.17f, 1.24f, -3f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineTo(1.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 1f, 9.25f)
                verticalLineToRelative(-6.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(3.46f)
                curveToRelative(0.35f, 0.1f, 0.68f, 0.23f, 1f, 0.39f)
                verticalLineTo(2.75f)
                curveTo(14f, 1.78f, 13.22f, 1f, 12.25f, 1f)
                horizontalLineTo(1.75f)
                close()
                moveTo(16f, 11.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-5.56f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, 0.3f)
                lineToRelative(-0.59f, 1.37f)
                horizontalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(0.71f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.46f, -0.3f)
                lineToRelative(0.22f, -0.5f)
                lineToRelative(0.64f, 1.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.93f, 0.02f)
                lineToRelative(0.68f, -1.68f)
                lineToRelative(0.2f, 0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, 0.26f)
                horizontalLineTo(14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.41f)
                lineTo(13f, 10.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.9f, 0.05f)
                lineToRelative(-0.58f, 1.44f)
                lineToRelative(-0.63f, -1.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.46f, -0.33f)
                close()
            }
        }.build()
        return _VideoPersonPulse16!!
    }

@Suppress("ObjectPropertyName")
private var _VideoPersonPulse16: ImageVector? = null
