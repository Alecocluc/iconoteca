package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TvUsb28: ImageVector
    get() {
        if (_TvUsb28 != null) {
            return _TvUsb28!!
        }
        _TvUsb28 = ImageVector.Builder(
            name = "TvUsb28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 4f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 7.25f)
                verticalLineToRelative(10.5f)
                curveTo(2f, 19.55f, 3.46f, 21f, 5.25f, 21f)
                horizontalLineToRelative(12.26f)
                lineToRelative(-0.01f, -0.26f)
                verticalLineTo(19.5f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(7.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(17.5f)
                curveToRelative(0.96f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(3.25f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.35f, 0f, 0.7f, 0.07f, 1f, 0.2f)
                verticalLineTo(7.26f)
                curveTo(26f, 5.45f, 24.54f, 4f, 22.75f, 4f)
                horizontalLineTo(5.25f)
                close()
                moveToRelative(1.5f, 19f)
                horizontalLineTo(18.4f)
                lineToRelative(0.6f, 1.06f)
                verticalLineToRelative(0.44f)
                horizontalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(13.75f, 0.67f)
                verticalLineTo(26f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-2.33f)
                lineToRelative(1.37f, -2.44f)
                arcToRelative(1f, 1f, 0f, false, false, 0.13f, -0.5f)
                verticalLineToRelative(-4.16f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                verticalLineToRelative(-2.65f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -0.92f)
                horizontalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2.57f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(4.17f)
                arcToRelative(1f, 1f, 0f, false, false, 0.13f, 0.49f)
                lineToRelative(1.37f, 2.44f)
                close()
                moveToRelative(1f, -10.17f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2.07f)
                horizontalLineToRelative(-3f)
                verticalLineTo(13.5f)
                close()
            }
        }.build()
        return _TvUsb28!!
    }

@Suppress("ObjectPropertyName")
private var _TvUsb28: ImageVector? = null
