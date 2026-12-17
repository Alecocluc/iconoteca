package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonBoardAdd24: ImageVector
    get() {
        if (_PersonBoardAdd24 != null) {
            return _PersonBoardAdd24!!
        }
        _PersonBoardAdd24 = ImageVector.Builder(
            name = "PersonBoardAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(8.5f)
                curveTo(3f, 16.55f, 4.46f, 18f, 6.25f, 18f)
                horizontalLineToRelative(4.77f)
                arcToRelative(6.62f, 6.62f, 0f, false, true, 0.3f, -2.53f)
                curveToRelative(-0.26f, 0.02f, -0.53f, 0.03f, -0.82f, 0.03f)
                arcToRelative(6.12f, 6.12f, 0f, false, true, -3.24f, -0.76f)
                arcToRelative(3.1f, 3.1f, 0f, false, true, -0.94f, -0.83f)
                curveToRelative(-0.2f, -0.3f, -0.32f, -0.66f, -0.32f, -1.16f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.58f, 0f, 1.09f, 0.33f, 1.34f, 0.82f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, 3.16f, -0.55f)
                verticalLineTo(6.25f)
                curveTo(18f, 4.45f, 16.54f, 3f, 14.75f, 3f)
                horizontalLineToRelative(-8.5f)
                close()
                moveToRelative(-0.24f, 16f)
                horizontalLineToRelative(5.16f)
                curveToRelative(0.13f, 0.53f, 0.32f, 1.03f, 0.56f, 1.5f)
                horizontalLineTo(8.75f)
                curveToRelative(-1.15f, 0f, -2.16f, -0.6f, -2.74f, -1.5f)
                close()
                moveTo(20.5f, 8.75f)
                verticalLineToRelative(2.98f)
                arcToRelative(6.46f, 6.46f, 0f, false, false, -1.5f, -0.56f)
                verticalLineTo(6.01f)
                curveToRelative(0.9f, 0.58f, 1.5f, 1.59f, 1.5f, 2.74f)
                close()
                moveTo(12.75f, 7.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, -4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 4.5f, 0f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveToRelative(-5f, 0.5f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(18f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(17f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                verticalLineTo(17f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(18f)
                close()
            }
        }.build()
        return _PersonBoardAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonBoardAdd24: ImageVector? = null
