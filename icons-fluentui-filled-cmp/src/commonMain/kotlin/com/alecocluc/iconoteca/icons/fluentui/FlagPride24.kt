package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlagPride24: ImageVector
    get() {
        if (_FlagPride24 != null) {
            return _FlagPride24!!
        }
        _FlagPride24 = ImageVector.Builder(
            name = "FlagPride24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFFE62C46)),
            ) {
                moveTo(4f, 4f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(4f)
                verticalLineTo(4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFF36D38)),
            ) {
                moveTo(4f, 6f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFFFD23E)),
            ) {
                moveTo(4f, 8f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(4f)
                verticalLineTo(8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF61BC51)),
            ) {
                moveTo(4f, 10f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(4f)
                verticalLineTo(10f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF1793E8)),
            ) {
                moveTo(4f, 12f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                verticalLineToRelative(-2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFB73FBB)),
            ) {
                moveTo(4f, 13.5f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(1.75f)
                horizontalLineTo(4f)
                verticalLineTo(13.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.75f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(17.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(16.5f)
                horizontalLineToRelative(15.75f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-12f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(3.75f)
                close()
                moveToRelative(0.75f, 1.5f)
                horizontalLineToRelative(15f)
                verticalLineTo(15f)
                horizontalLineToRelative(-15f)
                verticalLineTo(4.5f)
                close()
            }
        }.build()
        return _FlagPride24!!
    }

@Suppress("ObjectPropertyName")
private var _FlagPride24: ImageVector? = null
