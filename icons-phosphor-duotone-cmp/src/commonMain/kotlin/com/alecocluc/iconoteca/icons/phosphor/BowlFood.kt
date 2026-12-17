package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.BowlFood: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 112f)
                arcToRelative(96f, 96f, 0f, false, true, -56f, 87.3f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineToRelative(-8.7f)
                arcTo(96f, 96f, 0f, false, true, 32f, 112f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 104f)
                horizontalLineToRelative(-8.37f)
                arcToRelative(88f, 88f, 0f, false, false, -175.26f, 0f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                arcToRelative(104.35f, 104.35f, 0f, false, false, 56f, 92.28f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineToRelative(-3.72f)
                arcTo(104.35f, 104.35f, 0f, false, false, 232f, 112f)
                arcTo(8f, 8f, 0f, false, false, 224f, 104f)
                close()
                moveTo(173.48f, 56.23f)
                quadToRelative(2.75f, 2.25f, 5.27f, 4.75f)
                arcToRelative(87.92f, 87.92f, 0f, false, false, -49.15f, 43f)
                horizontalLineTo(100.1f)
                arcTo(72.26f, 72.26f, 0f, false, true, 168f, 56f)
                curveTo(169.83f, 56f, 171.66f, 56.09f, 173.48f, 56.23f)
                close()
                moveToRelative(15.91f, 18.2f)
                arcTo(71.45f, 71.45f, 0f, false, true, 199.54f, 104f)
                horizontalLineTo(148.12f)
                arcTo(71.84f, 71.84f, 0f, false, true, 189.39f, 74.43f)
                close()
                moveTo(128f, 40f)
                arcToRelative(71.87f, 71.87f, 0f, false, true, 19f, 2.57f)
                arcTo(88.36f, 88.36f, 0f, false, false, 83.33f, 104f)
                horizontalLineTo(56.46f)
                arcTo(72.08f, 72.08f, 0f, false, true, 128f, 40f)
                close()
                moveToRelative(36.66f, 152f)
                arcTo(8f, 8f, 0f, false, false, 160f, 199.3f)
                verticalLineTo(208f)
                horizontalLineTo(96f)
                verticalLineToRelative(-8.7f)
                arcTo(8f, 8f, 0f, false, false, 91.34f, 192f)
                arcToRelative(88.29f, 88.29f, 0f, false, true, -51f, -72f)
                horizontalLineTo(215.63f)
                arcTo(88.29f, 88.29f, 0f, false, true, 164.66f, 192f)
                close()
            }
        }.build()
        return _BowlFood!!
    }

@Suppress("ObjectPropertyName")
private var _BowlFood: ImageVector? = null
