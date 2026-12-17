package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoUsb48: ImageVector
    get() {
        if (_VideoUsb48 != null) {
            return _VideoUsb48!!
        }
        _VideoUsb48 = ImageVector.Builder(
            name = "VideoUsb48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.25f, 7f)
                arcTo(6.25f, 6.25f, 0f, false, false, 6f, 13.25f)
                verticalLineToRelative(0.8f)
                curveToRelative(0.24f, -0.03f, 0.5f, -0.05f, 0.75f, -0.05f)
                horizontalLineToRelative(5.5f)
                arcTo(4.75f, 4.75f, 0f, false, true, 17f, 18.75f)
                verticalLineToRelative(3.13f)
                curveToRelative(1.21f, 0.86f, 2f, 2.27f, 2f, 3.87f)
                verticalLineToRelative(6.58f)
                curveToRelative(0f, 0.87f, -0.23f, 1.71f, -0.68f, 2.45f)
                lineToRelative(-0.13f, 0.22f)
                horizontalLineToRelative(8.56f)
                curveTo(30.2f, 35f, 33f, 32.2f, 33f, 28.75f)
                verticalLineToRelative(-15.5f)
                curveTo(33f, 9.8f, 30.2f, 7f, 26.75f, 7f)
                horizontalLineToRelative(-14.5f)
                close()
                moveTo(35f, 28.34f)
                lineToRelative(5.9f, 4.08f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 5.1f, -2.68f)
                verticalLineTo(12.26f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -5.1f, -2.68f)
                lineTo(35f, 13.66f)
                verticalLineToRelative(14.68f)
                close()
                moveTo(6.75f, 16f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4f, 18.75f)
                verticalLineToRelative(4.35f)
                curveToRelative(-1.15f, 0.33f, -2f, 1.4f, -2f, 2.65f)
                verticalLineToRelative(6.58f)
                curveToRelative(0f, 0.5f, 0.14f, 1f, 0.4f, 1.42f)
                lineToRelative(2.56f, 4.29f)
                curveToRelative(0.03f, 0.04f, 0.04f, 0.08f, 0.04f, 0.13f)
                verticalLineToRelative(3.08f)
                arcTo(2.75f, 2.75f, 0f, false, false, 7.75f, 44f)
                horizontalLineToRelative(3.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 14f, 41.25f)
                verticalLineToRelative(-3.08f)
                curveToRelative(0f, -0.05f, 0.01f, -0.1f, 0.04f, -0.13f)
                lineToRelative(2.57f, -4.3f)
                curveToRelative(0.25f, -0.42f, 0.39f, -0.9f, 0.39f, -1.4f)
                verticalLineToRelative(-6.59f)
                curveToRelative(0f, -1.26f, -0.85f, -2.32f, -2f, -2.65f)
                verticalLineToRelative(-4.35f)
                arcTo(2.75f, 2.75f, 0f, false, false, 12.25f, 16f)
                horizontalLineToRelative(-5.5f)
                close()
                moveToRelative(5.75f, 7f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-4.25f)
                curveToRelative(0f, -0.14f, 0.11f, -0.25f, 0.25f, -0.25f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.14f, 0f, 0.25f, 0.11f, 0.25f, 0.25f)
                verticalLineTo(23f)
                close()
            }
        }.build()
        return _VideoUsb48!!
    }

@Suppress("ObjectPropertyName")
private var _VideoUsb48: ImageVector? = null
