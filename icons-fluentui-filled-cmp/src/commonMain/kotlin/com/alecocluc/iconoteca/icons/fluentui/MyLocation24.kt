package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MyLocation24: ImageVector
    get() {
        if (_MyLocation24 != null) {
            return _MyLocation24!!
        }
        _MyLocation24 = ImageVector.Builder(
            name = "MyLocation24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.88f)
                verticalLineTo(4.31f)
                arcToRelative(7.75f, 7.75f, 0f, false, true, 6.69f, 6.7f)
                lineTo(21f, 11f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(19.69f)
                arcTo(7.75f, 7.75f, 0f, false, true, 13f, 19.69f)
                verticalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0.12f)
                verticalLineTo(19.69f)
                arcTo(7.75f, 7.75f, 0f, false, true, 4.31f, 13f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(4.31f)
                arcToRelative(7.75f, 7.75f, 0f, false, true, 6.7f, -6.69f)
                lineTo(11f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(0f, 4.25f)
                arcToRelative(5.75f, 5.75f, 0f, true, false, 0f, 11.5f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, 0f, -11.5f)
                close()
                moveTo(12f, 8f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                close()
            }
        }.build()
        return _MyLocation24!!
    }

@Suppress("ObjectPropertyName")
private var _MyLocation24: ImageVector? = null
