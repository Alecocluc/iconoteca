package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TShirt: ImageVector
    get() {
        if (_TShirt != null) {
            return _TShirt!!
        }
        _TShirt = ImageVector.Builder(
            name = "TShirt",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(246.17f, 57.9f)
                lineTo(198.09f, 29.65f)
                horizontalLineToRelative(0f)
                arcTo(11.9f, 11.9f, 0f, false, false, 192f, 28f)
                horizontalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                arcToRelative(20f, 20f, 0f, false, true, -40f, 0f)
                arcTo(12f, 12f, 0f, false, false, 96f, 28f)
                horizontalLineTo(64f)
                arcToRelative(11.9f, 11.9f, 0f, false, false, -6.07f, 1.66f)
                horizontalLineToRelative(0f)
                lineTo(9.83f, 57.9f)
                arcTo(20.18f, 20.18f, 0f, false, false, 2f, 84f)
                lineToRelative(17.9f, 36.8f)
                arcTo(19.62f, 19.62f, 0f, false, false, 37.67f, 132f)
                horizontalLineTo(52f)
                verticalLineToRelative(76f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(184f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(132f)
                horizontalLineToRelative(14.32f)
                arcToRelative(19.64f, 19.64f, 0f, false, false, 17.75f, -11.17f)
                lineTo(254f, 84f)
                arcTo(20.18f, 20.18f, 0f, false, false, 246.17f, 57.9f)
                close()
                moveTo(40.37f, 108f)
                lineTo(25.16f, 76.73f)
                lineTo(52f, 61f)
                verticalLineToRelative(47f)
                close()
                moveTo(180f, 204f)
                horizontalLineTo(76f)
                verticalLineTo(52f)
                horizontalLineToRelative(9.67f)
                arcToRelative(44f, 44f, 0f, false, false, 84.68f, 0f)
                horizontalLineTo(180f)
                close()
                moveToRelative(35.62f, -96f)
                horizontalLineTo(204f)
                verticalLineTo(61f)
                lineToRelative(26.83f, 15.76f)
                close()
            }
        }.build()
        return _TShirt!!
    }

@Suppress("ObjectPropertyName")
private var _TShirt: ImageVector? = null
