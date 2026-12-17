package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BowlFood: ImageVector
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
                moveTo(224f, 108f)
                horizontalLineTo(211.9f)
                arcToRelative(84f, 84f, 0f, false, false, -167.8f, 0f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                arcToRelative(100.32f, 100.32f, 0f, false, false, 56f, 89.82f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineToRelative(-6.18f)
                arcTo(100.32f, 100.32f, 0f, false, false, 228f, 112f)
                arcTo(4f, 4f, 0f, false, false, 224f, 108f)
                close()
                moveToRelative(-20.11f, 0f)
                horizontalLineTo(141.05f)
                arcToRelative(75.92f, 75.92f, 0f, false, true, 50.16f, -38.14f)
                arcTo(75.45f, 75.45f, 0f, false, true, 203.89f, 108f)
                close()
                moveTo(186f, 62.93f)
                arcTo(83.92f, 83.92f, 0f, false, false, 132.08f, 108f)
                horizontalLineTo(94.68f)
                arcTo(76.22f, 76.22f, 0f, false, true, 168f, 52f)
                curveToRelative(2.33f, 0f, 4.68f, 0.13f, 7f, 0.34f)
                arcTo(76.81f, 76.81f, 0f, false, true, 186f, 62.93f)
                close()
                moveTo(128f, 36f)
                arcToRelative(75.48f, 75.48f, 0f, false, true, 34.3f, 8.21f)
                arcTo(84.26f, 84.26f, 0f, false, false, 86.41f, 108f)
                horizontalLineTo(52.11f)
                arcTo(76.09f, 76.09f, 0f, false, true, 128f, 36f)
                close()
                moveToRelative(38.33f, 159.66f)
                arcTo(4f, 4f, 0f, false, false, 164f, 199.3f)
                verticalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineToRelative(-8.7f)
                arcToRelative(4f, 4f, 0f, false, false, -2.33f, -3.64f)
                arcTo(92.33f, 92.33f, 0f, false, true, 36.09f, 116f)
                horizontalLineTo(219.91f)
                arcTo(92.33f, 92.33f, 0f, false, true, 166.33f, 195.66f)
                close()
            }
        }.build()
        return _BowlFood!!
    }

@Suppress("ObjectPropertyName")
private var _BowlFood: ImageVector? = null
