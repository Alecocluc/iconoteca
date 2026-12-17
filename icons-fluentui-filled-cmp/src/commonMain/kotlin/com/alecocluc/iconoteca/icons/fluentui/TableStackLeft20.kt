package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableStackLeft20: ImageVector
    get() {
        if (_TableStackLeft20 != null) {
            return _TableStackLeft20!!
        }
        _TableStackLeft20 = ImageVector.Builder(
            name = "TableStackLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 16.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(13f)
                close()
                moveTo(17f, 5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-4f)
                verticalLineTo(3f)
                horizontalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(-5f, -2f)
                verticalLineToRelative(4f)
                horizontalLineTo(8f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(12f)
                close()
                moveToRelative(0f, 5f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                verticalLineTo(8f)
                close()
                moveToRelative(5f, 4f)
                verticalLineTo(8f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(-9f, 1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(13f)
                close()
                moveToRelative(9f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                close()
            }
        }.build()
        return _TableStackLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _TableStackLeft20: ImageVector? = null
