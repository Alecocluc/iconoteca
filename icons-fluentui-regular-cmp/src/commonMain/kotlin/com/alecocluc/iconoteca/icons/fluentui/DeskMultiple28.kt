package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DeskMultiple28: ImageVector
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
                moveTo(20.75f, 6.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.75f, 2.75f)
                verticalLineToRelative(14f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(13f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(8.25f)
                arcTo(2.75f, 2.75f, 0f, false, true, 10.25f, 24f)
                horizontalLineToRelative(-5.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 21.25f)
                verticalLineToRelative(-12f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 6.5f)
                horizontalLineToRelative(16f)
                close()
                moveTo(3.5f, 21.25f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(13f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(8.25f)
                close()
                moveTo(20.75f, 4f)
                curveTo(23.65f, 4f, 26f, 6.35f, 26f, 9.25f)
                verticalLineToRelative(11.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(9.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineTo(4.8f)
                arcTo(2.75f, 2.75f, 0f, false, true, 7.25f, 4f)
                horizontalLineToRelative(13.5f)
                close()
                moveTo(9.25f, 15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.5f)
                close()
                moveToRelative(-4.5f, -7f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(2.25f)
                horizontalLineTo(22f)
                verticalLineTo(9.25f)
                curveTo(22f, 8.56f, 21.44f, 8f, 20.75f, 8f)
                horizontalLineToRelative(-16f)
                close()
            }
        }.build()
        return _DeskMultiple28!!
    }

@Suppress("ObjectPropertyName")
private var _DeskMultiple28: ImageVector? = null
