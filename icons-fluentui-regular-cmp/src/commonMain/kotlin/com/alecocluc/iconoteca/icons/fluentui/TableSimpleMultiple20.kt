package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableSimpleMultiple20: ImageVector
    get() {
        if (_TableSimpleMultiple20 != null) {
            return _TableSimpleMultiple20!!
        }
        _TableSimpleMultiple20 = ImageVector.Builder(
            name = "TableSimpleMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 15f)
                horizontalLineToRelative(8f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 2f)
                horizontalLineToRelative(-8f)
                close()
                moveTo(14f, 8f)
                horizontalLineTo(9f)
                verticalLineTo(3f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(8f)
                close()
                moveTo(8f, 8f)
                horizontalLineTo(3f)
                verticalLineTo(4.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineTo(8f)
                verticalLineToRelative(5f)
                close()
                moveTo(3f, 9f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(5f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 12.5f)
                verticalLineTo(9f)
                close()
                moveToRelative(6f, 0f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(9f)
                verticalLineTo(9f)
                close()
                moveToRelative(-1.5f, 9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.45f, -2f)
                horizontalLineTo(6.1f)
                curveToRelative(0.2f, 0.58f, 0.76f, 1f, 1.41f, 1f)
                horizontalLineToRelative(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 17f, 13.25f)
                verticalLineTo(7.5f)
                curveToRelative(0f, -0.65f, -0.42f, -1.2f, -1f, -1.41f)
                verticalLineTo(5.05f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2f, 2.45f)
                verticalLineToRelative(5.75f)
                arcTo(4.75f, 4.75f, 0f, false, true, 13.25f, 18f)
                horizontalLineTo(7.5f)
                close()
            }
        }.build()
        return _TableSimpleMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimpleMultiple20: ImageVector? = null
