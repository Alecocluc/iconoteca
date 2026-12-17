package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlignRight28: ImageVector
    get() {
        if (_AlignRight28 != null) {
            return _AlignRight28!!
        }
        _AlignRight28 = ImageVector.Builder(
            name = "AlignRight28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(22.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(2.75f)
                close()
                moveTo(19.25f, 5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 22f, 7.75f)
                verticalLineToRelative(2.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 19.25f, 13f)
                horizontalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 3f, 10.25f)
                verticalLineToRelative(-2.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5.75f, 5f)
                horizontalLineToRelative(13.5f)
                close()
                moveToRelative(1.25f, 2.75f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(5.75f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-2.5f)
                close()
                moveTo(19.25f, 15f)
                arcTo(2.75f, 2.75f, 0f, false, true, 22f, 17.75f)
                verticalLineToRelative(2.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 19.25f, 23f)
                horizontalLineToRelative(-8f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.75f, -2.75f)
                verticalLineToRelative(-2.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 11.25f, 15f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(1.25f, 2.75f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-8f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(8f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _AlignRight28!!
    }

@Suppress("ObjectPropertyName")
private var _AlignRight28: ImageVector? = null
