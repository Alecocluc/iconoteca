package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableStackBelow16: ImageVector
    get() {
        if (_TableStackBelow16 != null) {
            return _TableStackBelow16!!
        }
        _TableStackBelow16 = ImageVector.Builder(
            name = "TableStackBelow16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(11f)
                close()
                moveToRelative(-9f, -12f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(13f, 9f)
                horizontalLineToRelative(-2f)
                verticalLineTo(6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(-3f, 0f)
                horizontalLineTo(6f)
                verticalLineTo(6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3f)
                close()
                moveTo(5f, 9f)
                horizontalLineTo(3f)
                verticalLineTo(6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(1f, -6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                horizontalLineTo(6f)
                verticalLineTo(3f)
                close()
                moveToRelative(5f, 0f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(3f)
                close()
                moveTo(5f, 3f)
                verticalLineToRelative(2f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _TableStackBelow16!!
    }

@Suppress("ObjectPropertyName")
private var _TableStackBelow16: ImageVector? = null
