package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Board28: ImageVector
    get() {
        if (_Board28 != null) {
            return _Board28!!
        }
        _Board28 = ImageVector.Builder(
            name = "Board28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 3f)
                verticalLineToRelative(6.5f)
                horizontalLineTo(3f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineToRelative(6.75f)
                close()
                moveTo(15f, 3f)
                verticalLineToRelative(13.5f)
                horizontalLineToRelative(10f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21.25f, 3f)
                horizontalLineTo(15f)
                close()
                moveToRelative(10f, 15f)
                horizontalLineTo(15f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(6.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 25f, 21.25f)
                verticalLineTo(18f)
                close()
                moveToRelative(-11.5f, 7f)
                verticalLineTo(11f)
                horizontalLineTo(3f)
                verticalLineToRelative(10.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.75f, 25f)
                horizontalLineToRelative(6.75f)
                close()
            }
        }.build()
        return _Board28!!
    }

@Suppress("ObjectPropertyName")
private var _Board28: ImageVector? = null
