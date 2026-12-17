package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataHistogram24: ImageVector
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
                moveTo(7.5f, 10f)
                verticalLineToRelative(11f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-8f)
                curveTo(3f, 11.01f, 4f, 10f, 5.25f, 10f)
                horizontalLineTo(7.5f)
                close()
                moveToRelative(5.25f, -7f)
                curveTo(13.99f, 3f, 15f, 4f, 15f, 5.25f)
                verticalLineTo(21f)
                horizontalLineTo(9f)
                verticalLineTo(5.25f)
                curveTo(9f, 4.01f, 10f, 3f, 11.25f, 3f)
                horizontalLineToRelative(1.5f)
                close()
                moveToRelative(6f, 4f)
                curveTo(19.99f, 7f, 21f, 8f, 21f, 9.25f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(16.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(2.25f)
                close()
            }
        }.build()
        return _DataHistogram24!!
    }

@Suppress("ObjectPropertyName")
private var _DataHistogram24: ImageVector? = null
