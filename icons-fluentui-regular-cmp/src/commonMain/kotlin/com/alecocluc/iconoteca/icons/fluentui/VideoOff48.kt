package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoOff48: ImageVector
    get() {
        if (_VideoOff48 != null) {
            return _VideoOff48!!
        }
        _VideoOff48 = ImageVector.Builder(
            name = "VideoOff48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(31.75f, 33.52f)
                lineToRelative(10.12f, 10.11f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineTo(6.13f, 4.37f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.76f, 1.76f)
                lineToRelative(4.11f, 4.12f)
                arcToRelative(6.25f, 6.25f, 0f, false, false, -4.48f, 6f)
                verticalLineToRelative(15.5f)
                curveTo(4f, 35.2f, 6.8f, 38f, 10.25f, 38f)
                horizontalLineToRelative(15.5f)
                curveToRelative(2.84f, 0f, 5.24f, -1.9f, 6f, -4.48f)
                close()
                moveToRelative(-2.25f, -2.25f)
                verticalLineToRelative(0.48f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, 3.75f)
                horizontalLineToRelative(-15.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineToRelative(-15.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, -3.75f)
                horizontalLineToRelative(0.48f)
                lineTo(29.5f, 31.27f)
                close()
                moveTo(44f, 32.74f)
                arcTo(3.25f, 3.25f, 0f, false, true, 40.6f, 36f)
                lineToRelative(-7.93f, -7.93f)
                lineToRelative(7.66f, 5.29f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.17f, -0.62f)
                verticalLineTo(15.26f)
                curveToRelative(0f, -0.6f, -0.68f, -0.97f, -1.17f, -0.62f)
                lineTo(32f, 20.39f)
                verticalLineToRelative(7.01f)
                lineToRelative(-2.5f, -2.5f)
                verticalLineToRelative(-8.65f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineTo(17.1f)
                lineTo(14.6f, 10f)
                horizontalLineToRelative(11.15f)
                curveTo(29.2f, 10f, 32f, 12.8f, 32f, 16.25f)
                verticalLineToRelative(1.1f)
                lineToRelative(6.9f, -4.77f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 5.1f, 2.68f)
                verticalLineToRelative(17.48f)
                close()
            }
        }.build()
        return _VideoOff48!!
    }

@Suppress("ObjectPropertyName")
private var _VideoOff48: ImageVector? = null
