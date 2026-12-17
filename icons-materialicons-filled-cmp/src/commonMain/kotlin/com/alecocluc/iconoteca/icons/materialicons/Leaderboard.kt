package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Leaderboard: ImageVector
    get() {
        if (_Leaderboard != null) {
            return _Leaderboard!!
        }
        _Leaderboard = ImageVector.Builder(
            name = "Leaderboard",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 21f)
                horizontalLineTo(2f)
                verticalLineTo(9f)
                horizontalLineToRelative(5.5f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(7.25f, -18f)
                horizontalLineToRelative(-5.5f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(5.5f)
                verticalLineTo(3f)
                close()
                moveTo(22f, 11f)
                horizontalLineToRelative(-5.5f)
                verticalLineToRelative(10f)
                horizontalLineTo(22f)
                verticalLineTo(11f)
                close()
            }
        }.build()
        return _Leaderboard!!
    }

@Suppress("ObjectPropertyName")
private var _Leaderboard: ImageVector? = null
