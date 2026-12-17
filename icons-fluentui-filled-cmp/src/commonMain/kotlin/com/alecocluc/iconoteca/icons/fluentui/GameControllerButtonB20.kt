package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GameControllerButtonB20: ImageVector
    get() {
        if (_GameControllerButtonB20 != null) {
            return _GameControllerButtonB20!!
        }
        _GameControllerButtonB20 = ImageVector.Builder(
            name = "GameControllerButtonB20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                close()
                moveTo(8.5f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2.25f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 1.13f, -4.2f)
                arcTo(2.24f, 2.24f, 0f, false, false, 10.25f, 6f)
                horizontalLineTo(8.5f)
                close()
                moveToRelative(2.25f, 4.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(9f)
                verticalLineToRelative(-2.5f)
                horizontalLineToRelative(1.75f)
                close()
                moveToRelative(-0.5f, -3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(9f)
                verticalLineTo(7f)
                horizontalLineToRelative(1.25f)
                close()
            }
        }.build()
        return _GameControllerButtonB20!!
    }

@Suppress("ObjectPropertyName")
private var _GameControllerButtonB20: ImageVector? = null
