package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableStackRight20: ImageVector
    get() {
        if (_TableStackRight20 != null) {
            return _TableStackRight20!!
        }
        _TableStackRight20 = ImageVector.Builder(
            name = "TableStackRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-13f)
                close()
                moveTo(3f, 15f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
                moveToRelative(5f, 2f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(8f)
                close()
                moveToRelative(0f, -5f)
                horizontalLineToRelative(4f)
                verticalLineTo(8f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                close()
                moveTo(3f, 8f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                verticalLineTo(8f)
                horizontalLineTo(3f)
                close()
                moveToRelative(9f, -1f)
                horizontalLineTo(8f)
                verticalLineTo(3f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(7f)
                close()
                moveTo(3f, 7f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4f)
                horizontalLineTo(3f)
                close()
            }
        }.build()
        return _TableStackRight20!!
    }

@Suppress("ObjectPropertyName")
private var _TableStackRight20: ImageVector? = null
