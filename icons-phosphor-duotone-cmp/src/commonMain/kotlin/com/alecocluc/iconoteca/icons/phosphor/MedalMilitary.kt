package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.MedalMilitary: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(168f, 184f)
                arcToRelative(40f, 40f, 0f, true, true, -40f, -40f)
                arcTo(40f, 40f, 0f, false, true, 168f, 184f)
                close()
                moveTo(207f, 40f)
                horizontalLineTo(168f)
                verticalLineToRelative(85.82f)
                lineToRelative(42.72f, -19.42f)
                arcTo(9f, 9f, 0f, false, false, 216f, 98.2f)
                verticalLineTo(49f)
                arcTo(9f, 9f, 0f, false, false, 207f, 40f)
                close()
                moveTo(88f, 40f)
                horizontalLineTo(49f)
                arcToRelative(9f, 9f, 0f, false, false, -9f, 9f)
                verticalLineTo(98.2f)
                arcToRelative(9f, 9f, 0f, false, false, 5.28f, 8.2f)
                lineTo(88f, 125.82f)
                close()
            }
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
                moveTo(160f, 48f)
                verticalLineToRelative(72.67f)
                lineToRelative(-32f, 14.54f)
                lineTo(96f, 120.67f)
                verticalLineTo(48f)
                close()
                moveTo(48f, 98.21f)
                verticalLineTo(49f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineTo(80f)
                verticalLineToRelative(65.39f)
                lineTo(48.59f, 99.12f)
                arcTo(1f, 1f, 0f, false, true, 48f, 98.21f)
                close()
                moveTo(128f, 216f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 128f, 216f)
                close()
                moveTo(208f, 98.21f)
                arcToRelative(1f, 1f, 0f, false, true, -0.59f, 0.91f)
                lineTo(176f, 113.39f)
                verticalLineTo(48f)
                horizontalLineToRelative(31f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                close()
            }
        }.build()
        return _MedalMilitary!!
    }

@Suppress("ObjectPropertyName")
private var _MedalMilitary: ImageVector? = null
