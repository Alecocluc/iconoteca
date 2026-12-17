package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AppStore24: ImageVector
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
                moveToRelative(0f, 1.5f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                close()
                moveTo(9.37f, 15.25f)
                lineToRelative(-0.51f, 0.88f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.34f, -0.67f)
                lineToRelative(0.04f, -0.09f)
                lineToRelative(0.07f, -0.12f)
                horizontalLineToRelative(1.74f)
                close()
                moveToRelative(3.92f, -5.23f)
                lineTo(15.01f, 13f)
                horizontalLineToRelative(1.74f)
                curveToRelative(0.38f, 0f, 0.7f, 0.29f, 0.75f, 0.65f)
                verticalLineToRelative(0.1f)
                curveToRelative(0f, 0.38f, -0.28f, 0.7f, -0.65f, 0.75f)
                horizontalLineToRelative(-0.97f)
                lineToRelative(0.5f, 0.87f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.24f, 0.84f)
                lineToRelative(-0.06f, -0.09f)
                lineToRelative(-2.66f, -4.6f)
                lineToRelative(0.87f, -1.5f)
                close()
                moveToRelative(-0.03f, -2.92f)
                curveToRelative(0.33f, 0.2f, 0.46f, 0.6f, 0.32f, 0.94f)
                lineToRelative(-0.05f, 0.09f)
                lineTo(10.68f, 13f)
                horizontalLineToRelative(1.73f)
                lineToRelative(0.87f, 1.5f)
                horizontalLineTo(7.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.49f)
                horizontalLineToRelative(1.8f)
                lineToRelative(2.18f, -3.74f)
                lineToRelative(-0.67f, -1.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.2f, -0.96f)
                lineToRelative(0.08f, -0.06f)
                curveToRelative(0.33f, -0.19f, 0.74f, -0.1f, 0.97f, 0.19f)
                lineToRelative(0.05f, 0.08f)
                lineToRelative(0.24f, 0.41f)
                lineToRelative(0.24f, -0.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.02f, -0.28f)
                close()
            }
        }.build()
        return _AppStore24!!
    }

@Suppress("ObjectPropertyName")
private var _AppStore24: ImageVector? = null
