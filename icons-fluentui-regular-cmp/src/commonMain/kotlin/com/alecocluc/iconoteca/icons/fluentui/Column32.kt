package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Column32: ImageVector
    get() {
        if (_Column32 != null) {
            return _Column32!!
        }
        _Column32 = ImageVector.Builder(
            name = "Column32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 3f)
                curveTo(7.55f, 3f, 9f, 4.46f, 9f, 6.25f)
                verticalLineToRelative(19.5f)
                curveTo(9f, 27.55f, 7.54f, 29f, 5.75f, 29f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(1.75f)
                curveTo(6.44f, 27f, 7f, 26.44f, 7f, 25.75f)
                verticalLineTo(6.25f)
                curveTo(7f, 5.56f, 6.44f, 5f, 5.75f, 5f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(1.75f)
                close()
                moveToRelative(12f, 0f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(19.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-3.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 11f, 25.75f)
                verticalLineTo(6.25f)
                curveTo(11f, 4.45f, 12.46f, 3f, 14.25f, 3f)
                horizontalLineToRelative(3.5f)
                close()
                moveTo(28f, 3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-1.75f)
                curveTo(25.56f, 5f, 25f, 5.56f, 25f, 6.25f)
                verticalLineToRelative(19.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineTo(28f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-1.75f)
                arcTo(3.25f, 3.25f, 0f, false, true, 23f, 25.75f)
                verticalLineTo(6.25f)
                curveTo(23f, 4.45f, 24.46f, 3f, 26.25f, 3f)
                horizontalLineTo(28f)
                close()
                moveTo(14.25f, 5f)
                curveTo(13.56f, 5f, 13f, 5.56f, 13f, 6.25f)
                verticalLineToRelative(19.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(6.25f)
                curveTo(19f, 5.56f, 18.44f, 5f, 17.75f, 5f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _Column32!!
    }

@Suppress("ObjectPropertyName")
private var _Column32: ImageVector? = null
