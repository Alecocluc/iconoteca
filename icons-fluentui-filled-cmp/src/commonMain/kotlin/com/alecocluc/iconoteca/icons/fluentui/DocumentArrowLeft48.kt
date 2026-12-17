package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentArrowLeft48: ImageVector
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
                moveTo(13f, 24f)
                arcToRelative(11f, 11f, 0f, true, true, 0f, 22f)
                arcToRelative(11f, 11f, 0f, false, true, 0f, -22f)
                close()
                moveToRelative(11f, -8.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 27.75f, 19f)
                horizontalLineTo(40f)
                verticalLineToRelative(22f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(22.38f)
                arcTo(13f, 13f, 0f, false, false, 8f, 23f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(13f)
                verticalLineToRelative(11.25f)
                close()
                moveTo(11.7f, 29.29f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-5f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.42f)
                lineToRelative(5f, 5f)
                arcToRelative(1f, 1f, 0f, true, false, 1.4f, -1.42f)
                lineTo(8.42f, 36f)
                horizontalLineTo(20f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(8.41f)
                lineToRelative(3.3f, -3.3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                close()
                moveTo(39.47f, 16.5f)
                horizontalLineTo(27.75f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(4.46f)
                lineTo(39.46f, 16.5f)
                close()
            }
        }.build()
        return _DocumentArrowLeft48!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentArrowLeft48: ImageVector? = null
