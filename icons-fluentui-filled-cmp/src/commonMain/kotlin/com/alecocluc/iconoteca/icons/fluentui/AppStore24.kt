package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AppStore24: ImageVector
    get() {
        if (_AppStore24 != null) {
            return _AppStore24!!
        }
        _AppStore24 = ImageVector.Builder(
            name = "AppStore24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
                moveTo(9.37f, 15.25f)
                horizontalLineTo(7.63f)
                lineToRelative(-0.07f, 0.12f)
                lineToRelative(-0.04f, 0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.28f, 0.74f)
                lineToRelative(0.06f, -0.08f)
                lineToRelative(0.5f, -0.88f)
                close()
                moveToRelative(3.92f, -5.23f)
                lineToRelative(-0.87f, 1.5f)
                lineToRelative(2.66f, 4.6f)
                lineToRelative(0.06f, 0.09f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.28f, -0.74f)
                lineToRelative(-0.04f, -0.1f)
                lineToRelative(-0.5f, -0.87f)
                horizontalLineToRelative(0.97f)
                curveToRelative(0.34f, -0.05f, 0.6f, -0.31f, 0.64f, -0.64f)
                lineToRelative(0.01f, -0.1f)
                verticalLineToRelative(-0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.65f, -0.65f)
                horizontalLineToRelative(-1.84f)
                lineToRelative(-1.72f, -2.99f)
                close()
                moveToRelative(-0.03f, -2.92f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.97f, 0.19f)
                lineToRelative(-0.05f, 0.08f)
                lineToRelative(-0.24f, 0.41f)
                lineToRelative(-0.24f, -0.4f)
                lineToRelative(-0.05f, -0.09f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.87f, -0.24f)
                lineToRelative(-0.1f, 0.05f)
                lineToRelative(-0.09f, 0.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.23f, 0.86f)
                lineToRelative(0.04f, 0.1f)
                lineToRelative(0.67f, 1.15f)
                lineTo(8.95f, 13f)
                horizontalLineToRelative(-1.7f)
                lineToRelative(-0.1f, 0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.49f)
                horizontalLineToRelative(6.13f)
                lineTo(12.4f, 13f)
                horizontalLineToRelative(-1.73f)
                lineToRelative(2.85f, -4.87f)
                lineToRelative(0.05f, -0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.32f, -0.93f)
                close()
            }
        }.build()
        return _AppStore24!!
    }

@Suppress("ObjectPropertyName")
private var _AppStore24: ImageVector? = null
