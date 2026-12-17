package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Pnpm: ImageVector
    get() {
        if (_Pnpm != null) {
            return _Pnpm!!
        }
        _Pnpm = ImageVector.Builder(
            name = "Pnpm",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineToRelative(7.5f)
                horizontalLineToRelative(7.5f)
                verticalLineTo(0f)
                close()
                moveToRelative(8.25f, 0f)
                verticalLineToRelative(7.5f)
                horizontalLineToRelative(7.498f)
                verticalLineTo(0f)
                close()
                moveToRelative(8.25f, 0f)
                verticalLineToRelative(7.5f)
                horizontalLineTo(24f)
                verticalLineTo(0f)
                close()
                moveTo(2f, 2f)
                horizontalLineToRelative(3.5f)
                verticalLineToRelative(3.5f)
                horizontalLineTo(2f)
                close()
                moveToRelative(8.25f, 0f)
                horizontalLineToRelative(3.498f)
                verticalLineToRelative(3.5f)
                horizontalLineTo(10.25f)
                close()
                moveToRelative(8.25f, 0f)
                horizontalLineTo(22f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(-3.5f)
                close()
                moveTo(8.25f, 8.25f)
                verticalLineToRelative(7.5f)
                horizontalLineToRelative(7.498f)
                verticalLineToRelative(-7.5f)
                close()
                moveToRelative(8.25f, 0f)
                verticalLineToRelative(7.5f)
                horizontalLineTo(24f)
                verticalLineToRelative(-7.5f)
                close()
                moveToRelative(2f, 2f)
                horizontalLineTo(22f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(-3.5f)
                close()
                moveTo(0f, 16.5f)
                verticalLineTo(24f)
                horizontalLineToRelative(7.5f)
                verticalLineToRelative(-7.5f)
                close()
                moveToRelative(8.25f, 0f)
                verticalLineTo(24f)
                horizontalLineToRelative(7.498f)
                verticalLineToRelative(-7.5f)
                close()
                moveToRelative(8.25f, 0f)
                verticalLineTo(24f)
                horizontalLineTo(24f)
                verticalLineToRelative(-7.5f)
                close()
            }
        }.build()
        return _Pnpm!!
    }

@Suppress("ObjectPropertyName")
private var _Pnpm: ImageVector? = null
