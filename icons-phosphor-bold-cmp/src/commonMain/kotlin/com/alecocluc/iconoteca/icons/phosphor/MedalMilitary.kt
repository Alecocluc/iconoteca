package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.MedalMilitary: ImageVector
    get() {
        if (_MedalMilitary != null) {
            return _MedalMilitary!!
        }
        _MedalMilitary = ImageVector.Builder(
            name = "MedalMilitary",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(207f, 28f)
                horizontalLineTo(49f)
                arcTo(21f, 21f, 0f, false, false, 28f, 49f)
                verticalLineTo(98.21f)
                arcToRelative(21f, 21f, 0f, false, false, 12.31f, 19.11f)
                lineToRelative(56f, 25.47f)
                arcToRelative(52f, 52f, 0f, true, false, 63.32f, 0f)
                lineToRelative(56f, -25.47f)
                arcTo(21f, 21f, 0f, false, false, 228f, 98.21f)
                verticalLineTo(49f)
                arcTo(21f, 21f, 0f, false, false, 207f, 28f)
                close()
                moveTo(128f, 130.82f)
                lineToRelative(-28f, -12.73f)
                verticalLineTo(52f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(66.09f)
                close()
                moveTo(52f, 52f)
                horizontalLineTo(76f)
                verticalLineToRelative(55.18f)
                lineTo(52f, 96.27f)
                close()
                moveToRelative(76f, 160f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 128f, 212f)
                close()
                moveTo(204f, 96.27f)
                lineToRelative(-24f, 10.91f)
                verticalLineTo(52f)
                horizontalLineToRelative(24f)
                close()
            }
        }.build()
        return _MedalMilitary!!
    }

@Suppress("ObjectPropertyName")
private var _MedalMilitary: ImageVector? = null
