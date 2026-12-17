package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DataHistogram28: ImageVector
    get() {
        if (_DataHistogram28 != null) {
            return _DataHistogram28!!
        }
        _DataHistogram28 = ImageVector.Builder(
            name = "DataHistogram28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.75f, 3f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.75f, 2.75f)
                verticalLineTo(8f)
                horizontalLineToRelative(3.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 25f, 10.75f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-9.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5.75f, 12f)
                horizontalLineTo(9.5f)
                verticalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 12.25f, 3f)
                horizontalLineToRelative(3.5f)
                close()
                moveToRelative(-10f, 10.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(8.75f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-10f)
                horizontalLineTo(5.75f)
                close()
                moveToRelative(6.5f, -9f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineTo(23.5f)
                horizontalLineToRelative(6f)
                verticalLineTo(5.75f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-3.5f)
                close()
                moveToRelative(6.25f, 19f)
                horizontalLineToRelative(5f)
                verticalLineTo(10.75f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(18.5f)
                verticalLineToRelative(14f)
                close()
            }
        }.build()
        return _DataHistogram28!!
    }

@Suppress("ObjectPropertyName")
private var _DataHistogram28: ImageVector? = null
