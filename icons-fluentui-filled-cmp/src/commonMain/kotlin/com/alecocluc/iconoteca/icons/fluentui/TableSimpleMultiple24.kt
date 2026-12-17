package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableSimpleMultiple24: ImageVector
    get() {
        if (_TableSimpleMultiple24 != null) {
            return _TableSimpleMultiple24!!
        }
        _TableSimpleMultiple24 = ImageVector.Builder(
            name = "TableSimpleMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.75f, 19f)
                horizontalLineTo(11.5f)
                verticalLineToRelative(-7.5f)
                horizontalLineTo(19f)
                verticalLineToRelative(4.25f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                close()
                moveTo(19f, 10f)
                horizontalLineToRelative(-7.5f)
                verticalLineTo(2f)
                horizontalLineToRelative(4.25f)
                curveTo(17.55f, 2f, 19f, 3.46f, 19f, 5.25f)
                verticalLineTo(10f)
                close()
                moveToRelative(-9f, 0f)
                verticalLineTo(2f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 5.25f)
                verticalLineTo(10f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(0f, 9f)
                verticalLineToRelative(-7.5f)
                horizontalLineTo(2f)
                verticalLineToRelative(4.25f)
                curveTo(2f, 17.55f, 3.46f, 19f, 5.25f, 19f)
                horizontalLineTo(10f)
                close()
                moveToRelative(-1.75f, 3f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3f, -2f)
                horizontalLineToRelative(10.5f)
                curveTo(18.1f, 20f, 20f, 18.1f, 20f, 15.75f)
                verticalLineTo(5.25f)
                curveToRelative(1.18f, 0.49f, 2f, 1.65f, 2f, 3f)
                verticalLineToRelative(8.25f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -5.5f, 5.5f)
                horizontalLineTo(8.25f)
                close()
            }
        }.build()
        return _TableSimpleMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimpleMultiple24: ImageVector? = null
