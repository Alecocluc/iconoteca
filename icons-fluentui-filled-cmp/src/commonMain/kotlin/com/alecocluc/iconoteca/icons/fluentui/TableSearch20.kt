package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableSearch20: ImageVector
    get() {
        if (_TableSearch20 != null) {
            return _TableSearch20!!
        }
        _TableSearch20 = ImageVector.Builder(
            name = "TableSearch20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 17f)
                horizontalLineToRelative(1.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 12f)
                verticalLineTo(8f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 12f)
                horizontalLineTo(8.74f)
                arcTo(4.5f, 4.5f, 0f, false, false, 8f, 10.67f)
                verticalLineTo(8f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.56f, 15.44f)
                lineTo(10.12f, 17f)
                horizontalLineTo(12f)
                verticalLineToRelative(-4f)
                horizontalLineTo(8.97f)
                arcToRelative(4.55f, 4.55f, 0f, false, true, -0.4f, 2.44f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 9f)
                curveToRelative(0.93f, 0f, 1.78f, 0.28f, 2.5f, 0.76f)
                verticalLineTo(8f)
                horizontalLineTo(3f)
                verticalLineToRelative(1.26f)
                arcTo(4.5f, 4.5f, 0f, false, true, 4.5f, 9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 7f)
                horizontalLineToRelative(4f)
                verticalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineTo(13f)
                verticalLineToRelative(4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3f)
                verticalLineToRelative(4f)
                horizontalLineTo(8f)
                verticalLineTo(3f)
                horizontalLineToRelative(4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 3f)
                verticalLineToRelative(4f)
                horizontalLineTo(3f)
                verticalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineTo(7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 17f)
                curveToRelative(0.79f, 0f, 1.51f, -0.26f, 2.1f, -0.7f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(7.3f, 15.6f)
                arcTo(3.5f, 3.5f, 0f, true, false, 4.5f, 17f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
            }
        }.build()
        return _TableSearch20!!
    }

@Suppress("ObjectPropertyName")
private var _TableSearch20: ImageVector? = null
