package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlagPride32: ImageVector
    get() {
        if (_FlagPride32 != null) {
            return _FlagPride32!!
        }
        _FlagPride32 = ImageVector.Builder(
            name = "FlagPride32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFFB73FBB)),
            ) {
                moveTo(5f, 16f)
                horizontalLineToRelative(22f)
                verticalLineToRelative(3.5f)
                horizontalLineTo(5f)
                verticalLineTo(16f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF1793E8)),
            ) {
                moveTo(5f, 13f)
                horizontalLineToRelative(22f)
                verticalLineToRelative(4f)
                horizontalLineTo(5f)
                verticalLineToRelative(-4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF61BC51)),
            ) {
                moveTo(5f, 11f)
                horizontalLineToRelative(22f)
                verticalLineToRelative(3f)
                horizontalLineTo(5f)
                verticalLineToRelative(-3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFFFD23E)),
            ) {
                moveTo(5f, 9f)
                horizontalLineToRelative(22f)
                verticalLineToRelative(3f)
                horizontalLineTo(5f)
                verticalLineTo(9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFF36D38)),
            ) {
                moveTo(5f, 6f)
                horizontalLineToRelative(22f)
                verticalLineToRelative(4f)
                horizontalLineTo(5f)
                verticalLineTo(6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFE62C46)),
            ) {
                moveTo(5f, 4f)
                horizontalLineToRelative(22f)
                verticalLineToRelative(3f)
                horizontalLineTo(5f)
                verticalLineTo(4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(22f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(16f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(6f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(4f)
                close()
                moveToRelative(2f, 15f)
                horizontalLineToRelative(20f)
                verticalLineTo(5f)
                horizontalLineTo(6f)
                verticalLineToRelative(14f)
                close()
            }
        }.build()
        return _FlagPride32!!
    }

@Suppress("ObjectPropertyName")
private var _FlagPride32: ImageVector? = null
