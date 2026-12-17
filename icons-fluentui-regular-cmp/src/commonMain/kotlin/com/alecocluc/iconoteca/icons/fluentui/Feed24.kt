package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Feed24: ImageVector
    get() {
        if (_Feed24 != null) {
            return _Feed24!!
        }
        _Feed24 = ImageVector.Builder(
            name = "Feed24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.53f, 7.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(5.78f, 15f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(-0.75f, -3.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(15f, 21f)
                curveToRelative(0.94f, 0f, 1.75f, -0.67f, 1.93f, -1.6f)
                lineToRelative(0.48f, -2.4f)
                horizontalLineToRelative(2.84f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(9.26f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.26f)
                horizontalLineTo(14.5f)
                verticalLineTo(5.25f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-8f)
                curveTo(3.01f, 3f, 2f, 4f, 2f, 5.25f)
                verticalLineToRelative(12.5f)
                curveTo(2f, 19.55f, 3.46f, 21f, 5.25f, 21f)
                horizontalLineTo(15f)
                close()
                moveTo(3.5f, 5.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(8f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(13.76f)
                curveToRelative(0f, 0.17f, 0.02f, 0.33f, 0.06f, 0.49f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(5.25f)
                close()
                moveToRelative(11f, 3.25f)
                horizontalLineToRelative(3.11f)
                curveToRelative(-0.04f, 0.1f, -0.07f, 0.2f, -0.09f, 0.32f)
                lineTo(15.46f, 19.1f)
                arcToRelative(0.49f, 0.49f, 0f, false, true, -0.96f, -0.1f)
                verticalLineTo(8.5f)
                close()
                moveToRelative(4.5f, 0.61f)
                arcToRelative(0.76f, 0.76f, 0f, false, true, 1.5f, 0.15f)
                verticalLineToRelative(5.99f)
                curveToRelative(0f, 0.14f, -0.11f, 0.25f, -0.25f, 0.25f)
                horizontalLineToRelative(-2.54f)
                lineTo(19f, 9.11f)
                close()
            }
        }.build()
        return _Feed24!!
    }

@Suppress("ObjectPropertyName")
private var _Feed24: ImageVector? = null
