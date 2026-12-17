package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DataHistogram24: ImageVector
    get() {
        if (_DataHistogram24 != null) {
            return _DataHistogram24!!
        }
        _DataHistogram24 = ImageVector.Builder(
            name = "DataHistogram24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.25f, 3f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineTo(7f)
                horizontalLineToRelative(3.25f)
                curveTo(19.99f, 7f, 21f, 8f, 21f, 9.25f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-8f)
                curveTo(3f, 11.01f, 4f, 10f, 5.25f, 10f)
                horizontalLineTo(8.5f)
                verticalLineTo(5.25f)
                curveTo(8.5f, 4.01f, 9.5f, 3f, 10.75f, 3f)
                horizontalLineToRelative(2.5f)
                close()
                moveToRelative(-8f, 8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(7.25f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-8f)
                horizontalLineTo(5.25f)
                close()
                moveToRelative(5.5f, -7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(19.5f)
                horizontalLineToRelative(4f)
                verticalLineTo(5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-2.5f)
                close()
                moveToRelative(4.75f, 15f)
                horizontalLineToRelative(4f)
                verticalLineTo(9.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(15.5f)
                verticalLineToRelative(11f)
                close()
            }
        }.build()
        return _DataHistogram24!!
    }

@Suppress("ObjectPropertyName")
private var _DataHistogram24: ImageVector? = null
