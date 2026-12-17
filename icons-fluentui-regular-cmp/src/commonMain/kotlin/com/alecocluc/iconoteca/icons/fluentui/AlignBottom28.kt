package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlignBottom28: ImageVector
    get() {
        if (_AlignBottom28 != null) {
            return _AlignBottom28!!
        }
        _AlignBottom28 = ImageVector.Builder(
            name = "AlignBottom28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.75f, 25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(22.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(2.75f)
                close()
                moveTo(5f, 19.25f)
                arcTo(2.75f, 2.75f, 0f, false, false, 7.75f, 22f)
                horizontalLineToRelative(2.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 13f, 19.25f)
                verticalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 10.25f, 3f)
                horizontalLineToRelative(-2.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 5f, 5.75f)
                verticalLineToRelative(13.5f)
                close()
                moveToRelative(2.75f, 1.25f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(5.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-2.5f)
                close()
                moveTo(15f, 19.25f)
                arcTo(2.75f, 2.75f, 0f, false, false, 17.75f, 22f)
                horizontalLineToRelative(2.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 23f, 19.25f)
                verticalLineToRelative(-8f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -2.75f, -2.75f)
                horizontalLineToRelative(-2.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 15f, 11.25f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(2.75f, 1.25f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-8f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _AlignBottom28!!
    }

@Suppress("ObjectPropertyName")
private var _AlignBottom28: ImageVector? = null
