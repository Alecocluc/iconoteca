package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlignTop28: ImageVector
    get() {
        if (_AlignTop28 != null) {
            return _AlignTop28!!
        }
        _AlignTop28 = ImageVector.Builder(
            name = "AlignTop28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.75f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(22.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(2.75f)
                close()
                moveTo(5f, 8.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 7.75f, 6f)
                horizontalLineToRelative(2.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 13f, 8.75f)
                verticalLineToRelative(13.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 10.25f, 25f)
                horizontalLineToRelative(-2.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5f, 22.25f)
                verticalLineTo(8.75f)
                close()
                moveTo(7.75f, 7.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(8.75f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-2.5f)
                close()
                moveTo(15f, 8.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 17.75f, 6f)
                horizontalLineToRelative(2.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 23f, 8.75f)
                verticalLineToRelative(8f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.75f, 2.75f)
                horizontalLineToRelative(-2.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 15f, 16.75f)
                verticalLineToRelative(-8f)
                close()
                moveToRelative(2.75f, -1.25f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-8f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _AlignTop28!!
    }

@Suppress("ObjectPropertyName")
private var _AlignTop28: ImageVector? = null
