package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.StarAdd32: ImageVector
    get() {
        if (_StarAdd32 != null) {
            return _StarAdd32!!
        }
        _StarAdd32 = ImageVector.Builder(
            name = "StarAdd32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.4f, 11.35f)
                arcToRelative(1f, 1f, 0f, false, true, -0.75f, -0.55f)
                lineToRelative(-3.2f, -6.52f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.9f, 0f)
                lineToRelative(-3.2f, 6.52f)
                arcToRelative(1f, 1f, 0f, false, true, -0.75f, 0.55f)
                lineTo(4.43f, 12.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.28f, 0.85f)
                lineToRelative(5.2f, 5.1f)
                arcToRelative(1f, 1f, 0f, false, true, 0.28f, 0.88f)
                lineTo(8.41f, 26.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.72f, 0.53f)
                lineToRelative(4.6f, -2.43f)
                curveToRelative(0.07f, 0.33f, 0.17f, 0.66f, 0.28f, 0.98f)
                lineToRelative(-4.4f, 2.33f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.19f, -1.58f)
                lineToRelative(1.23f, -7.18f)
                lineToRelative(-5.2f, -5.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.83f, -2.55f)
                lineToRelative(7.18f, -1.05f)
                lineToRelative(3.2f, -6.52f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.69f, 0f)
                lineToRelative(3.2f, 6.52f)
                lineToRelative(7.17f, 1.05f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.83f, 2.55f)
                lineToRelative(-1.06f, 1.05f)
                curveToRelative(-0.29f, -0.2f, -0.59f, -0.37f, -0.9f, -0.53f)
                lineToRelative(1.26f, -1.23f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.28f, -0.85f)
                lineToRelative(-7.17f, -1.05f)
                close()
                moveTo(22.5f, 30f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 0f, 15f)
                close()
                moveToRelative(1f, -12.25f)
                verticalLineToRelative(3.75f)
                horizontalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(23.5f)
                verticalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(23f)
                horizontalLineToRelative(-3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(22f)
                verticalLineToRelative(-3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
            }
        }.build()
        return _StarAdd32!!
    }

@Suppress("ObjectPropertyName")
private var _StarAdd32: ImageVector? = null
