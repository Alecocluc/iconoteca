package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TvUsb24: ImageVector
    get() {
        if (_TvUsb24 != null) {
            return _TvUsb24!!
        }
        _TvUsb24 = ImageVector.Builder(
            name = "TvUsb24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.75f, 3f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 5.75f)
                verticalLineToRelative(8.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 17f)
                horizontalLineToRelative(9.75f)
                verticalLineToRelative(-1.5f)
                horizontalLineTo(4.75f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(14.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.36f, 0f, 0.7f, 0.07f, 1f, 0.2f)
                verticalLineTo(5.76f)
                arcTo(2.75f, 2.75f, 0f, false, false, 19.25f, 3f)
                horizontalLineTo(4.75f)
                close()
                moveToRelative(1f, 15.5f)
                horizontalLineToRelative(9f)
                lineToRelative(0.16f, 0.28f)
                lineToRelative(0.8f, 1.22f)
                horizontalLineTo(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveTo(17.5f, 20f)
                lineToRelative(-1.34f, -2.04f)
                arcToRelative(1f, 1f, 0f, false, true, -0.16f, -0.55f)
                verticalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                verticalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3.44f)
                arcToRelative(1f, 1f, 0f, false, true, -0.17f, 0.55f)
                lineTo(21.5f, 20f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(3f, -8.5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(13f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _TvUsb24!!
    }

@Suppress("ObjectPropertyName")
private var _TvUsb24: ImageVector? = null
