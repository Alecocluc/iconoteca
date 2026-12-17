package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MedalMilitary: ImageVector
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
                moveTo(207f, 36f)
                horizontalLineTo(49f)
                arcTo(13f, 13f, 0f, false, false, 36f, 49f)
                verticalLineTo(98.21f)
                arcTo(13f, 13f, 0f, false, false, 43.62f, 110f)
                lineToRelative(70.72f, 32.14f)
                arcToRelative(44f, 44f, 0f, true, false, 27.32f, 0f)
                lineTo(212.38f, 110f)
                arcTo(13f, 13f, 0f, false, false, 220f, 98.21f)
                verticalLineTo(49f)
                arcTo(13f, 13f, 0f, false, false, 207f, 36f)
                close()
                moveToRelative(-43f, 8f)
                verticalLineToRelative(79.24f)
                lineToRelative(-36f, 16.37f)
                lineTo(92f, 123.24f)
                verticalLineTo(44f)
                close()
                moveTo(44f, 98.21f)
                verticalLineTo(49f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                horizontalLineTo(84f)
                verticalLineToRelative(75.61f)
                lineTo(46.93f, 102.76f)
                arcTo(5f, 5f, 0f, false, true, 44f, 98.21f)
                close()
                moveTo(164f, 184f)
                arcToRelative(36f, 36f, 0f, true, true, -36f, -36f)
                arcTo(36f, 36f, 0f, false, true, 164f, 184f)
                close()
                moveToRelative(48f, -85.79f)
                arcToRelative(5f, 5f, 0f, false, true, -2.93f, 4.55f)
                lineTo(172f, 119.61f)
                verticalLineTo(44f)
                horizontalLineToRelative(35f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, 5f)
                close()
            }
        }.build()
        return _MedalMilitary!!
    }

@Suppress("ObjectPropertyName")
private var _MedalMilitary: ImageVector? = null
