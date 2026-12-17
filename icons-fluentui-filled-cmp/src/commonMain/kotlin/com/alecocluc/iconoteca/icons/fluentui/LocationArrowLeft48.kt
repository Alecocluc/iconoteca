package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationArrowLeft48: ImageVector
    get() {
        if (_LocationArrowLeft48 != null) {
            return _LocationArrowLeft48!!
        }
        _LocationArrowLeft48 = ImageVector.Builder(
            name = "LocationArrowLeft48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(37f, 32f)
                lineTo(26.91f, 42.7f)
                arcToRelative(4f, 4f, 0f, false, true, -5.82f, 0f)
                lineTo(11f, 32f)
                horizontalLineToRelative(0.04f)
                lineToRelative(-0.02f, -0.02f)
                lineToRelative(-0.02f, -0.03f)
                arcTo(17.05f, 17.05f, 0f, false, true, 7f, 21f)
                arcToRelative(17f, 17f, 0f, true, true, 30f, 10.95f)
                lineToRelative(-0.02f, 0.03f)
                lineToRelative(-0.02f, 0.02f)
                horizontalLineTo(37f)
                close()
                moveTo(22.88f, 16.88f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, -1.76f)
                lineToRelative(-5f, 5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 1.76f)
                lineToRelative(5f, 5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineToRelative(-2.86f, -2.87f)
                horizontalLineTo(31f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(20.02f)
                lineToRelative(2.86f, -2.87f)
                close()
            }
        }.build()
        return _LocationArrowLeft48!!
    }

@Suppress("ObjectPropertyName")
private var _LocationArrowLeft48: ImageVector? = null
