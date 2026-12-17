package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HomeMore48: ImageVector
    get() {
        if (_HomeMore48 != null) {
            return _HomeMore48!!
        }
        _HomeMore48 = ImageVector.Builder(
            name = "HomeMore48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26.25f, 24.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, -4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 4.5f, 0f)
                close()
                moveTo(17f, 26.75f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 0f, -4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, 4.5f)
                close()
                moveToRelative(16.25f, -2.25f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, -4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 4.5f, 0f)
                close()
                moveTo(24f, 33.75f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 0f, -4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, 4.5f)
                close()
                moveToRelative(-4.75f, -2.25f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, -4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 4.5f, 0f)
                close()
                moveTo(31f, 33.75f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 0f, -4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, 4.5f)
                close()
                moveToRelative(-4.6f, -27.9f)
                arcToRelative(3.78f, 3.78f, 0f, false, false, -4.8f, 0f)
                lineTo(8.44f, 16.6f)
                arcTo(3.91f, 3.91f, 0f, false, false, 7f, 19.63f)
                verticalLineTo(39.1f)
                arcTo(3.86f, 3.86f, 0f, false, false, 10.82f, 43f)
                horizontalLineToRelative(26.35f)
                arcTo(3.86f, 3.86f, 0f, false, false, 41f, 39.11f)
                verticalLineTo(19.63f)
                curveToRelative(0f, -1.18f, -0.53f, -2.3f, -1.43f, -3.03f)
                lineTo(26.39f, 5.86f)
                close()
                moveTo(33f, 40.42f)
                horizontalLineTo(10.82f)
                curveToRelative(-0.7f, 0f, -1.27f, -0.58f, -1.27f, -1.3f)
                verticalLineTo(19.63f)
                curveToRelative(0f, -0.4f, 0.18f, -0.77f, 0.48f, -1.01f)
                lineTo(23.2f, 7.88f)
                arcToRelative(1.26f, 1.26f, 0f, false, true, 1.6f, 0f)
                lineToRelative(13.17f, 10.74f)
                curveToRelative(0.3f, 0.24f, 0.48f, 0.62f, 0.48f, 1f)
                verticalLineToRelative(19.5f)
                curveToRelative(0f, 0.7f, -0.57f, 1.29f, -1.28f, 1.29f)
                horizontalLineTo(33f)
                close()
            }
        }.build()
        return _HomeMore48!!
    }

@Suppress("ObjectPropertyName")
private var _HomeMore48: ImageVector? = null
