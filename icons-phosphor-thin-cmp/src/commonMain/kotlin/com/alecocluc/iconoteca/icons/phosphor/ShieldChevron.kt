package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ShieldChevron: ImageVector
    get() {
        if (_ShieldChevron != null) {
            return _ShieldChevron!!
        }
        _ShieldChevron = ImageVector.Builder(
            name = "ShieldChevron",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 44f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 56f)
                verticalLineToRelative(58.77f)
                curveToRelative(0f, 86.87f, 73.54f, 115.7f, 88.28f, 120.6f)
                arcToRelative(11.65f, 11.65f, 0f, false, false, 7.44f, 0f)
                curveToRelative(14.74f, -4.9f, 88.28f, -33.73f, 88.28f, -120.6f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 208f, 44f)
                close()
                moveTo(129.2f, 227.79f)
                arcToRelative(3.53f, 3.53f, 0f, false, true, -2.4f, 0f)
                curveToRelative(-9.75f, -3.24f, -47f, -17.66f, -68f, -54.45f)
                lineTo(128f, 124.88f)
                lineToRelative(69.23f, 48.46f)
                curveTo(176.16f, 210.13f, 139f, 224.55f, 129.2f, 227.79f)
                close()
                moveToRelative(82.8f, -113f)
                curveToRelative(0f, 20.38f, -4.33f, 37.35f, -11f, 51.41f)
                lineToRelative(-70.68f, -49.48f)
                arcToRelative(4f, 4f, 0f, false, false, -4.58f, 0f)
                lineTo(55f, 166.2f)
                curveToRelative(-6.7f, -14.06f, -11f, -31f, -11f, -51.41f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _ShieldChevron!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldChevron: ImageVector? = null
