package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AppsAddInOff16: ImageVector
    get() {
        if (_AppsAddInOff16 != null) {
            return _AppsAddInOff16!!
        }
        _AppsAddInOff16 = ImageVector.Builder(
            name = "AppsAddInOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.21f, 2.92f)
                lineTo(1.15f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.07f, -1.06f)
                curveToRelative(-0.24f, 0.13f, -0.53f, 0.21f, -0.83f, 0.21f)
                horizontalLineToRelative(-8.5f)
                curveTo(2.78f, 14f, 2f, 13.22f, 2f, 12.25f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -0.3f, 0.08f, -0.58f, 0.21f, -0.83f)
                close()
                moveTo(12.29f, 13f)
                lineTo(8.5f, 9.2f)
                verticalLineTo(13f)
                horizontalLineToRelative(3.79f)
                close()
                moveTo(6.8f, 7.5f)
                lineTo(3f, 3.7f)
                verticalLineToRelative(3.8f)
                horizontalLineToRelative(3.8f)
                close()
                moveToRelative(0.71f, -3.75f)
                verticalLineToRelative(1.63f)
                lineToRelative(1f, 1f)
                verticalLineTo(3.75f)
                curveTo(8.5f, 2.78f, 7.72f, 2f, 6.75f, 2f)
                horizontalLineTo(4.12f)
                lineToRelative(1f, 1f)
                horizontalLineToRelative(1.63f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                close()
                moveToRelative(3.12f, 4.75f)
                lineToRelative(-1f, -1f)
                horizontalLineToRelative(2.63f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(2.63f)
                lineToRelative(-1f, -1f)
                verticalLineTo(9.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-1.63f)
                close()
                moveToRelative(2.38f, -7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(3f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(12f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(4f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(13f)
                verticalLineTo(1.5f)
                close()
                moveToRelative(-5.5f, 7f)
                horizontalLineTo(3f)
                verticalLineToRelative(3.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(7.5f)
                verticalLineTo(8.5f)
                close()
            }
        }.build()
        return _AppsAddInOff16!!
    }

@Suppress("ObjectPropertyName")
private var _AppsAddInOff16: ImageVector? = null
