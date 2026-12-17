package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationArrowUp48: ImageVector
    get() {
        if (_LocationArrowUp48 != null) {
            return _LocationArrowUp48!!
        }
        _LocationArrowUp48 = ImageVector.Builder(
            name = "LocationArrowUp48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(28.12f, 19.88f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineToRelative(-5f, -5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 0f)
                lineToRelative(-5f, 5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineToRelative(2.87f, -2.86f)
                verticalLineTo(28f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineTo(17.02f)
                lineToRelative(2.87f, 2.86f)
                close()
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
                moveToRelative(-1.94f, -1.62f)
                arcToRelative(14.5f, 14.5f, 0f, true, false, -22.11f, 0f)
                lineToRelative(0.3f, 0.36f)
                lineTo(22.91f, 41f)
                curveToRelative(0.59f, 0.63f, 1.59f, 0.63f, 2.18f, 0f)
                lineToRelative(9.66f, -10.25f)
                lineToRelative(0.3f, -0.36f)
                close()
            }
        }.build()
        return _LocationArrowUp48!!
    }

@Suppress("ObjectPropertyName")
private var _LocationArrowUp48: ImageVector? = null
