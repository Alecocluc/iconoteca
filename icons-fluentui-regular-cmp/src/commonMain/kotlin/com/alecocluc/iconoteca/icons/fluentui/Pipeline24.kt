package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pipeline24: ImageVector
    get() {
        if (_Pipeline24 != null) {
            return _Pipeline24!!
        }
        _Pipeline24 = ImageVector.Builder(
            name = "Pipeline24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6.25f)
                arcTo(2.25f, 2.25f, 0f, false, true, 6.49f, 6f)
                horizontalLineTo(17.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 4.49f, 0.25f)
                verticalLineToRelative(10.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -4.49f, 0.25f)
                horizontalLineTo(6.5f)
                arcTo(2.25f, 2.25f, 0f, false, true, 2f, 16.75f)
                verticalLineTo(6.25f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(6.25f)
                close()
                moveToRelative(1.5f, 9.25f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(-11f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(14f, -9.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(6.25f)
                close()
            }
        }.build()
        return _Pipeline24!!
    }

@Suppress("ObjectPropertyName")
private var _Pipeline24: ImageVector? = null
