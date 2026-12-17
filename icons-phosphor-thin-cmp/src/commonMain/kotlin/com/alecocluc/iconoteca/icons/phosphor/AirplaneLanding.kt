package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.AirplaneLanding: ImageVector
    get() {
        if (_AirplaneLanding != null) {
            return _AirplaneLanding!!
        }
        _AirplaneLanding = ImageVector.Builder(
            name = "AirplaneLanding",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(244f, 216f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(240f)
                arcTo(4f, 4f, 0f, false, true, 244f, 216f)
                close()
                moveToRelative(-21.08f, -28.15f)
                lineTo(46.29f, 138.4f)
                arcTo(36.12f, 36.12f, 0f, false, true, 20f, 103.73f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, true, 35.79f, 36.63f)
                lineToRelative(5.48f, 1.82f)
                arcToRelative(4f, 4f, 0f, false, true, 2.49f, 2.44f)
                lineTo(55.07f, 72.18f)
                lineTo(92f, 82.71f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, 15.79f, -11.38f)
                lineToRelative(5.48f, 1.82f)
                arcToRelative(4f, 4f, 0f, false, true, 2.42f, 2.25f)
                lineToRelative(23.25f, 55.42f)
                lineToRelative(62.7f, 17.52f)
                arcTo(36.1f, 36.1f, 0f, false, true, 228f, 148.33f)
                verticalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, true, -5.08f, 3.85f)
                close()
                moveTo(220f, 148.33f)
                arcToRelative(28.07f, 28.07f, 0f, false, false, -20.51f, -27f)
                lineToRelative(-64.57f, -18f)
                arcToRelative(4f, 4f, 0f, false, true, -2.61f, -2.31f)
                lineTo(109f, 45.47f)
                lineToRelative(-3.75f, -1.25f)
                arcTo(4f, 4f, 0f, false, false, 100f, 48f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, -5.1f, 3.85f)
                lineToRelative(-44f, -12.54f)
                arcToRelative(4f, 4f, 0f, false, true, -2.66f, -2.49f)
                lineTo(36.9f, 45.43f)
                lineToRelative(-3.64f, -1.21f)
                arcToRelative(3.95f, 3.95f, 0f, false, false, -3.6f, 0.55f)
                arcTo(4f, 4f, 0f, false, false, 28f, 48f)
                verticalLineToRelative(55.72f)
                arcToRelative(28.1f, 28.1f, 0f, false, false, 20.45f, 27f)
                lineToRelative(171.55f, 48f)
                close()
            }
        }.build()
        return _AirplaneLanding!!
    }

@Suppress("ObjectPropertyName")
private var _AirplaneLanding: ImageVector? = null
