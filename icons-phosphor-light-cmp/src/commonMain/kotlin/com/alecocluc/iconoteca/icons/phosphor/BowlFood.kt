package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BowlFood: ImageVector
    get() {
        if (_BowlFood != null) {
            return _BowlFood!!
        }
        _BowlFood = ImageVector.Builder(
            name = "BowlFood",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 106f)
                horizontalLineTo(213.77f)
                arcToRelative(86f, 86f, 0f, false, false, -171.54f, 0f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                arcToRelative(102.35f, 102.35f, 0f, false, false, 56f, 91.06f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(64f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineToRelative(-4.94f)
                arcTo(102.35f, 102.35f, 0f, false, false, 230f, 112f)
                arcTo(6f, 6f, 0f, false, false, 224f, 106f)
                close()
                moveTo(174.24f, 54.29f)
                arcToRelative(74.15f, 74.15f, 0f, false, true, 8.15f, 7.6f)
                arcTo(85.89f, 85.89f, 0f, false, false, 130.84f, 106f)
                horizontalLineTo(97.34f)
                arcTo(74.24f, 74.24f, 0f, false, true, 168f, 54f)
                curveTo(170.08f, 54f, 172.17f, 54.11f, 174.24f, 54.29f)
                close()
                moveTo(190.3f, 72.14f)
                arcTo(73.49f, 73.49f, 0f, false, true, 201.74f, 106f)
                horizontalLineTo(144.48f)
                arcTo(73.89f, 73.89f, 0f, false, true, 190.3f, 72.14f)
                close()
                moveTo(128f, 38f)
                arcToRelative(73.68f, 73.68f, 0f, false, true, 26.8f, 5f)
                arcToRelative(86.32f, 86.32f, 0f, false, false, -69.94f, 63f)
                horizontalLineTo(54.26f)
                arcTo(74.09f, 74.09f, 0f, false, true, 128f, 38f)
                close()
                moveToRelative(37.5f, 155.84f)
                arcToRelative(6f, 6f, 0f, false, false, -3.5f, 5.46f)
                verticalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(96f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-8.7f)
                arcToRelative(6f, 6f, 0f, false, false, -3.5f, -5.46f)
                arcTo(90.35f, 90.35f, 0f, false, true, 38.2f, 118f)
                horizontalLineTo(217.8f)
                arcTo(90.35f, 90.35f, 0f, false, true, 165.5f, 193.84f)
                close()
            }
        }.build()
        return _BowlFood!!
    }

@Suppress("ObjectPropertyName")
private var _BowlFood: ImageVector? = null
