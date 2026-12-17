package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.MedalMilitary: ImageVector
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
                moveTo(207f, 32f)
                horizontalLineTo(49f)
                arcTo(17f, 17f, 0f, false, false, 32f, 49f)
                verticalLineTo(98.21f)
                arcToRelative(17f, 17f, 0f, false, false, 10f, 15.47f)
                lineToRelative(62.6f, 28.45f)
                arcToRelative(48f, 48f, 0f, true, false, 46.88f, 0f)
                lineTo(214f, 113.68f)
                arcToRelative(17f, 17f, 0f, false, false, 10f, -15.47f)
                verticalLineTo(49f)
                arcTo(17f, 17f, 0f, false, false, 207f, 32f)
                close()
                moveTo(96f, 48f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(72.67f)
                lineToRelative(-32f, 14.54f)
                lineTo(96f, 120.67f)
                close()
                moveToRelative(32f, 168f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 128f, 216f)
                close()
            }
        }.build()
        return _MedalMilitary!!
    }

@Suppress("ObjectPropertyName")
private var _MedalMilitary: ImageVector? = null
