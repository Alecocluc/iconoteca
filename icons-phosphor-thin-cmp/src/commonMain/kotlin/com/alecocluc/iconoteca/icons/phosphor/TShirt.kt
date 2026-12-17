package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TShirt: ImageVector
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
                moveTo(245.68f, 64.73f)
                lineTo(193.91f, 36.49f)
                horizontalLineToRelative(0f)
                arcTo(4f, 4f, 0f, false, false, 192f, 36f)
                horizontalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                arcToRelative(28f, 28f, 0f, false, true, -56f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, false, -1.9f, 0.5f)
                horizontalLineToRelative(0f)
                lineTo(10.32f, 64.73f)
                arcToRelative(11.79f, 11.79f, 0f, false, false, -5f, 15.89f)
                lineToRelative(19.28f, 36.81f)
                arcToRelative(12.37f, 12.37f, 0f, false, false, 11f, 6.57f)
                horizontalLineTo(60f)
                verticalLineToRelative(84f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(124f)
                horizontalLineToRelative(24.33f)
                arcToRelative(12.37f, 12.37f, 0f, false, false, 11f, -6.57f)
                lineToRelative(19.28f, -36.81f)
                arcTo(11.79f, 11.79f, 0f, false, false, 245.68f, 64.73f)
                close()
                moveTo(35.67f, 116f)
                arcToRelative(4.46f, 4.46f, 0f, false, true, -4f, -2.28f)
                lineTo(12.44f, 76.91f)
                arcToRelative(3.79f, 3.79f, 0f, false, true, 1.71f, -5.15f)
                lineTo(60f, 46.74f)
                verticalLineTo(116f)
                close()
                moveTo(188f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(44f)
                horizontalLineTo(92.22f)
                arcToRelative(36f, 36f, 0f, false, false, 71.56f, 0f)
                horizontalLineTo(188f)
                close()
                moveTo(243.56f, 76.91f)
                lineToRelative(-19.27f, 36.81f)
                arcToRelative(4.46f, 4.46f, 0f, false, true, -4f, 2.28f)
                horizontalLineTo(196f)
                verticalLineTo(46.74f)
                lineToRelative(45.85f, 25f)
                arcTo(3.79f, 3.79f, 0f, false, true, 243.56f, 76.91f)
                close()
            }
        }.build()
        return _TShirt!!
    }

@Suppress("ObjectPropertyName")
private var _TShirt: ImageVector? = null
