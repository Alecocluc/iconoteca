package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MedalMilitary: ImageVector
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
                moveTo(207f, 34f)
                horizontalLineTo(49f)
                arcTo(15f, 15f, 0f, false, false, 34f, 49f)
                verticalLineTo(98.21f)
                arcToRelative(15f, 15f, 0f, false, false, 8.79f, 13.65f)
                lineTo(109.19f, 142f)
                arcToRelative(46f, 46f, 0f, true, false, 37.62f, 0f)
                lineToRelative(66.4f, -30.18f)
                arcTo(15f, 15f, 0f, false, false, 222f, 98.21f)
                verticalLineTo(49f)
                arcTo(15f, 15f, 0f, false, false, 207f, 34f)
                close()
                moveTo(162f, 46f)
                verticalLineToRelative(76f)
                lineToRelative(-34f, 15.45f)
                lineTo(94f, 122f)
                verticalLineTo(46f)
                close()
                moveTo(46f, 98.21f)
                verticalLineTo(49f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineTo(82f)
                verticalLineToRelative(70.5f)
                lineTo(47.76f, 100.94f)
                arcTo(3f, 3f, 0f, false, true, 46f, 98.21f)
                close()
                moveTo(162f, 184f)
                arcToRelative(34f, 34f, 0f, true, true, -34f, -34f)
                arcTo(34f, 34f, 0f, false, true, 162f, 184f)
                close()
                moveToRelative(48f, -85.79f)
                arcToRelative(3f, 3f, 0f, false, true, -1.76f, 2.73f)
                lineTo(174f, 116.5f)
                verticalLineTo(46f)
                horizontalLineToRelative(33f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                close()
            }
        }.build()
        return _MedalMilitary!!
    }

@Suppress("ObjectPropertyName")
private var _MedalMilitary: ImageVector? = null
