package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlagPride16: ImageVector
    get() {
        if (_FlagPride16 != null) {
            return _FlagPride16!!
        }
        _FlagPride16 = ImageVector.Builder(
            name = "FlagPride16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFFE62C46)),
            ) {
                moveTo(2.75f, 2.75f)
                horizontalLineToRelative(10.5f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(2.75f)
                verticalLineToRelative(-1.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFF36D38)),
            ) {
                moveTo(2.75f, 4f)
                horizontalLineToRelative(10.5f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(2.75f)
                verticalLineTo(4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFFFD23E)),
            ) {
                moveTo(2.75f, 5.25f)
                horizontalLineToRelative(10.5f)
                verticalLineTo(7f)
                horizontalLineTo(2.75f)
                verticalLineTo(5.25f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF61BC51)),
            ) {
                moveTo(2.75f, 6.5f)
                horizontalLineToRelative(10.5f)
                verticalLineToRelative(1.75f)
                horizontalLineTo(2.75f)
                verticalLineTo(6.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF1793E8)),
            ) {
                moveTo(2.75f, 7.75f)
                horizontalLineToRelative(10.5f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(2.75f)
                verticalLineToRelative(-1.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFB73FBB)),
            ) {
                moveTo(2.75f, 9f)
                horizontalLineToRelative(10.5f)
                verticalLineToRelative(1.25f)
                horizontalLineTo(2.75f)
                verticalLineTo(9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 2f)
                horizontalLineToRelative(11f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(3f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-11f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(3f, 3f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(10f)
                verticalLineTo(3f)
                horizontalLineTo(3f)
                close()
            }
        }.build()
        return _FlagPride16!!
    }

@Suppress("ObjectPropertyName")
private var _FlagPride16: ImageVector? = null
