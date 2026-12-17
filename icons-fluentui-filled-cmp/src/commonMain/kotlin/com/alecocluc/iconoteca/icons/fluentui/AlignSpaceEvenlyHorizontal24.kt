package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AlignSpaceEvenlyHorizontal24: ImageVector
    get() {
        if (_AlignSpaceEvenlyHorizontal24 != null) {
            return _AlignSpaceEvenlyHorizontal24!!
        }
        _AlignSpaceEvenlyHorizontal24 = ImageVector.Builder(
            name = "AlignSpaceEvenlyHorizontal24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 17.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 20f)
                horizontalLineToRelative(1f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8f, 17.5f)
                verticalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 4f)
                horizontalLineToRelative(-1f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 6.5f)
                verticalLineToRelative(11f)
                close()
                moveToRelative(7f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineToRelative(1f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 4f)
                horizontalLineToRelative(-1f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9f, 6.5f)
                verticalLineToRelative(11f)
                close()
                moveToRelative(7f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineToRelative(1f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, false, 19.5f, 4f)
                horizontalLineToRelative(-1f)
                arcTo(2.5f, 2.5f, 0f, false, false, 16f, 6.5f)
                verticalLineToRelative(11f)
                close()
            }
        }.build()
        return _AlignSpaceEvenlyHorizontal24!!
    }

@Suppress("ObjectPropertyName")
private var _AlignSpaceEvenlyHorizontal24: ImageVector? = null
