package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataHistogram28: ImageVector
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
                moveTo(9f, 25f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-9.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5.75f, 12f)
                horizontalLineTo(9f)
                verticalLineToRelative(13f)
                close()
                moveToRelative(5.75f, -22f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.75f, 2.75f)
                verticalLineTo(25f)
                horizontalLineToRelative(-7f)
                verticalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 13.25f, 3f)
                horizontalLineToRelative(1.5f)
                close()
                moveToRelative(7.5f, 5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 25f, 10.75f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(19f)
                verticalLineTo(8f)
                horizontalLineToRelative(3.25f)
                close()
            }
        }.build()
        return _DataHistogram28!!
    }

@Suppress("ObjectPropertyName")
private var _DataHistogram28: ImageVector? = null
