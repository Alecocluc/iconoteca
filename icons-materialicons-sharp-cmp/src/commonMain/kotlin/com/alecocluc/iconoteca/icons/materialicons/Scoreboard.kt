package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Scoreboard: ImageVector
    get() {
        if (_Scoreboard != null) {
            return _Scoreboard!!
        }
        _Scoreboard = ImageVector.Builder(
            name = "Scoreboard",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 13.5f)
                horizontalLineTo(16f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(3f)
                close()
                moveTo(22f, 4f)
                horizontalLineToRelative(-5f)
                verticalLineTo(2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineTo(9f)
                verticalLineTo(2f)
                horizontalLineTo(7f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(20f)
                verticalLineTo(4f)
                close()
                moveTo(9.5f, 12.5f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(3f)
                verticalLineTo(15f)
                horizontalLineTo(5f)
                verticalLineToRelative(-3.5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-1f)
                horizontalLineTo(5f)
                verticalLineTo(9f)
                horizontalLineToRelative(4.5f)
                verticalLineToRelative(3.5f)
                close()
                moveToRelative(3.25f, 5.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(18f)
                close()
                moveToRelative(0f, -3.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(1.5f)
                close()
                moveToRelative(0f, -3.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(11f)
                close()
                moveToRelative(0f, -3.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(1.5f)
                close()
                moveTo(19f, 9f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-4.5f)
                verticalLineTo(9f)
                horizontalLineTo(19f)
                close()
            }
        }.build()
        return _Scoreboard!!
    }

@Suppress("ObjectPropertyName")
private var _Scoreboard: ImageVector? = null
