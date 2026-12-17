package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarAdd32: ImageVector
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
                moveTo(22.5f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                close()
                moveTo(14.65f, 3.84f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.7f, 0f)
                lineToRelative(3.2f, 6.52f)
                lineToRelative(7.17f, 1.05f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.83f, 2.55f)
                lineToRelative(-1.06f, 1.05f)
                arcToRelative(8.98f, 8.98f, 0f, false, false, -1.88f, -0.96f)
                lineToRelative(0.82f, -0.8f)
                lineToRelative(-6.17f, -0.91f)
                arcToRelative(2f, 2f, 0f, false, true, -1.51f, -1.1f)
                lineTo(16f, 5.64f)
                lineToRelative(-2.75f, 5.6f)
                arcToRelative(2f, 2f, 0f, false, true, -1.5f, 1.1f)
                lineToRelative(-6.18f, 0.9f)
                lineToRelative(4.48f, 4.4f)
                arcToRelative(2f, 2f, 0f, false, true, 0.57f, 1.76f)
                lineToRelative(-1.06f, 6.18f)
                lineToRelative(4f, -2.11f)
                curveToRelative(0.07f, 0.7f, 0.22f, 1.38f, 0.45f, 2.02f)
                lineToRelative(-4.4f, 2.33f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.19f, -1.58f)
                lineToRelative(1.23f, -7.18f)
                lineToRelative(-5.2f, -5.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.83f, -2.55f)
                lineToRelative(7.18f, -1.05f)
                lineToRelative(3.2f, -6.52f)
                close()
                moveTo(22.75f, 17f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(3.75f)
                horizontalLineToRelative(-3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(22f)
                verticalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(23f)
                horizontalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(23.5f)
                verticalLineToRelative(-3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _StarAdd32!!
    }

@Suppress("ObjectPropertyName")
private var _StarAdd32: ImageVector? = null
