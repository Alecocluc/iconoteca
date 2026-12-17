package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentArrowLeft48: ImageVector
    get() {
        if (_DocumentArrowLeft48 != null) {
            return _DocumentArrowLeft48!!
        }
        _DocumentArrowLeft48 = ImageVector.Builder(
            name = "DocumentArrowLeft48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 8.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineTo(24f)
                verticalLineToRelative(8.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 27.75f, 19f)
                horizontalLineToRelative(9.75f)
                verticalLineToRelative(20.75f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(24.26f)
                curveToRelative(-0.52f, 0.9f, -1.16f, 1.75f, -1.88f, 2.5f)
                horizontalLineToRelative(13.37f)
                curveTo(38.1f, 44f, 40f, 42.1f, 40f, 39.75f)
                verticalLineTo(18.41f)
                curveToRelative(0f, -0.6f, -0.24f, -1.16f, -0.66f, -1.59f)
                lineTo(27.18f, 4.66f)
                curveToRelative(-0.43f, -0.42f, -1f, -0.66f, -1.6f, -0.66f)
                horizontalLineTo(12.26f)
                arcTo(4.25f, 4.25f, 0f, false, false, 8f, 8.25f)
                verticalLineTo(23f)
                curveToRelative(0.8f, -0.34f, 1.63f, -0.6f, 2.5f, -0.76f)
                verticalLineTo(8.25f)
                close()
                moveToRelative(24.98f, 8.25f)
                horizontalLineToRelative(-7.73f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(7.52f)
                lineToRelative(8.98f, 8.98f)
                close()
                moveTo(24f, 35f)
                arcToRelative(11f, 11f, 0f, true, true, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, 22f, 0f)
                close()
                moveToRelative(-12.3f, -5.7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-5f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.4f)
                lineToRelative(5f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.4f)
                lineTo(8.42f, 36f)
                horizontalLineTo(20f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(8.41f)
                lineToRelative(3.3f, -3.3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                close()
            }
        }.build()
        return _DocumentArrowLeft48!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentArrowLeft48: ImageVector? = null
