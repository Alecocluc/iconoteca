package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AlignSpaceEvenlyVertical24: ImageVector
    get() {
        if (_AlignSpaceEvenlyVertical24 != null) {
            return _AlignSpaceEvenlyVertical24!!
        }
        _AlignSpaceEvenlyVertical24 = ImageVector.Builder(
            name = "AlignSpaceEvenlyVertical24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 4.5f)
                verticalLineToRelative(1f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 8f)
                horizontalLineToRelative(11f)
                arcTo(2.5f, 2.5f, 0f, false, false, 20f, 5.5f)
                verticalLineToRelative(-1f)
                arcTo(2.5f, 2.5f, 0f, false, false, 17.5f, 2f)
                horizontalLineToRelative(-11f)
                close()
                moveToRelative(0f, 7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 11.5f)
                verticalLineToRelative(1f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 15f)
                horizontalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-1f)
                arcTo(2.5f, 2.5f, 0f, false, false, 17.5f, 9f)
                horizontalLineToRelative(-11f)
                close()
                moveToRelative(0f, 7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 18.5f)
                verticalLineToRelative(1f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 22f)
                horizontalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-1f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineToRelative(-11f)
                close()
            }
        }.build()
        return _AlignSpaceEvenlyVertical24!!
    }

@Suppress("ObjectPropertyName")
private var _AlignSpaceEvenlyVertical24: ImageVector? = null
