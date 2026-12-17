package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlagPride48: ImageVector
    get() {
        if (_FlagPride48 != null) {
            return _FlagPride48!!
        }
        _FlagPride48 = ImageVector.Builder(
            name = "FlagPride48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFFE62C46)),
            ) {
                moveTo(9f, 8f)
                horizontalLineToRelative(30f)
                verticalLineToRelative(4.5f)
                horizontalLineTo(9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFF36D38)),
            ) {
                moveTo(9f, 12f)
                horizontalLineToRelative(30f)
                verticalLineToRelative(4.5f)
                horizontalLineTo(9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFFFD23E)),
            ) {
                moveTo(9f, 16f)
                horizontalLineToRelative(30f)
                verticalLineToRelative(3.5f)
                horizontalLineTo(9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF61BC51)),
            ) {
                moveTo(9f, 19f)
                horizontalLineToRelative(30f)
                verticalLineToRelative(4.5f)
                horizontalLineTo(9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF1793E8)),
            ) {
                moveTo(9f, 23f)
                horizontalLineToRelative(30f)
                verticalLineToRelative(4.5f)
                horizontalLineTo(9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFB73FBB)),
            ) {
                moveTo(9f, 27f)
                horizontalLineToRelative(30f)
                verticalLineToRelative(4f)
                horizontalLineTo(9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 7.25f)
                curveTo(7f, 6.56f, 7.56f, 6f, 8.25f, 6f)
                horizontalLineToRelative(31.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(24.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(7.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(7.25f)
                close()
                moveTo(9.5f, 30.5f)
                horizontalLineToRelative(29f)
                verticalLineToRelative(-22f)
                horizontalLineToRelative(-29f)
                verticalLineToRelative(22f)
                close()
            }
        }.build()
        return _FlagPride48!!
    }

@Suppress("ObjectPropertyName")
private var _FlagPride48: ImageVector? = null
