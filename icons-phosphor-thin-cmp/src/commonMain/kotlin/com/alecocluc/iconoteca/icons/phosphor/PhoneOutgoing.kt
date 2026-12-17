package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PhoneOutgoing: ImageVector
    get() {
        if (_PhoneOutgoing != null) {
            return _PhoneOutgoing!!
        }
        _PhoneOutgoing = ImageVector.Builder(
            name = "PhoneOutgoing",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(157.17f, 98.83f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.66f)
                lineTo(198.34f, 52f)
                horizontalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(57.66f)
                lineTo(162.83f, 98.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                close()
                moveToRelative(70.74f, 75.75f)
                arcTo(52.25f, 52.25f, 0f, false, true, 176f, 220f)
                curveTo(98.8f, 220f, 36f, 157.2f, 36f, 80f)
                arcTo(52.25f, 52.25f, 0f, false, true, 81.42f, 28.09f)
                arcTo(12f, 12f, 0f, false, true, 93.9f, 35.28f)
                lineTo(115f, 82.42f)
                arcToRelative(12f, 12f, 0f, false, true, -1f, 11.36f)
                curveToRelative(-0.09f, 0.13f, -0.18f, 0.26f, -0.28f, 0.38f)
                lineToRelative(-21.2f, 25.21f)
                arcToRelative(3.9f, 3.9f, 0f, false, false, -0.18f, 3.69f)
                curveToRelative(7.84f, 16.05f, 24.65f, 32.73f, 40.89f, 40.57f)
                arcToRelative(3.9f, 3.9f, 0f, false, false, 3.7f, -0.21f)
                lineTo(161.8f, 142.3f)
                arcToRelative(3.37f, 3.37f, 0f, false, true, 0.38f, -0.28f)
                arcTo(12f, 12f, 0f, false, true, 173.56f, 141f)
                lineToRelative(47.22f, 21.16f)
                arcTo(12f, 12f, 0f, false, true, 227.91f, 174.58f)
                close()
                moveToRelative(-10.35f, -5.12f)
                lineTo(170.35f, 148.3f)
                arcToRelative(3.93f, 3.93f, 0f, false, false, -3.57f, 0.27f)
                lineTo(142f, 169.69f)
                lineToRelative(-0.37f, 0.28f)
                arcToRelative(12f, 12f, 0f, false, true, -11.79f, 0.87f)
                curveToRelative(-18f, -8.69f, -35.91f, -26.48f, -44.6f, -44.27f)
                arcTo(12f, 12f, 0f, false, true, 86f, 114.82f)
                curveToRelative(0.09f, -0.14f, 0.19f, -0.26f, 0.29f, -0.39f)
                lineToRelative(21.19f, -25.2f)
                arcToRelative(4f, 4f, 0f, false, false, 0.23f, -3.6f)
                lineTo(86.57f, 38.49f)
                arcTo(4f, 4f, 0f, false, false, 82.9f, 36f)
                arcToRelative(3.87f, 3.87f, 0f, false, false, -0.48f, 0f)
                arcTo(44.23f, 44.23f, 0f, false, false, 44f, 80f)
                curveToRelative(0f, 72.78f, 59.22f, 132f, 132f, 132f)
                arcToRelative(44.23f, 44.23f, 0f, false, false, 44f, -38.42f)
                arcTo(4f, 4f, 0f, false, false, 217.56f, 169.46f)
                close()
            }
        }.build()
        return _PhoneOutgoing!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneOutgoing: ImageVector? = null
