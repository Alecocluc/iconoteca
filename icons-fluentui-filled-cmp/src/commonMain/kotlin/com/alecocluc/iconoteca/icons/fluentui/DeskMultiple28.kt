package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DeskMultiple28: ImageVector
    get() {
        if (_DeskMultiple28 != null) {
            return _DeskMultiple28!!
        }
        _DeskMultiple28 = ImageVector.Builder(
            name = "DeskMultiple28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 21.25f)
                arcTo(2.75f, 2.75f, 0f, false, true, 10.25f, 24f)
                horizontalLineToRelative(-5.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 21.25f)
                verticalLineTo(13f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(8.25f)
                close()
                moveTo(20.75f, 6.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.75f, 2.75f)
                verticalLineToRelative(14f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(11.5f)
                horizontalLineTo(2f)
                verticalLineTo(9.25f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 6.5f)
                horizontalLineToRelative(16f)
                close()
                moveToRelative(0f, -2.5f)
                curveTo(23.65f, 4f, 26f, 6.35f, 26f, 9.25f)
                verticalLineToRelative(11.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(9.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineTo(4.8f)
                arcTo(2.75f, 2.75f, 0f, false, true, 7.25f, 4f)
                horizontalLineToRelative(13.5f)
                close()
                moveToRelative(-15f, 11.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _DeskMultiple28!!
    }

@Suppress("ObjectPropertyName")
private var _DeskMultiple28: ImageVector? = null
