package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Champagne: ImageVector
    get() {
        if (_Champagne != null) {
            return _Champagne!!
        }
        _Champagne = ImageVector.Builder(
            name = "Champagne",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(153.7f, 12.29f)
                arcTo(12f, 12f, 0f, false, false, 142.29f, 4f)
                horizontalLineTo(97.69f)
                arcToRelative(12f, 12f, 0f, false, false, -11.41f, 8.29f)
                arcTo(453.85f, 453.85f, 0f, false, false, 71.92f, 72.58f)
                curveToRelative(-7.44f, 45.34f, -4.28f, 77.86f, 9.37f, 96.66f)
                arcTo(44.11f, 44.11f, 0f, false, false, 108f, 186.72f)
                verticalLineTo(228f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(132f)
                verticalLineTo(186.72f)
                arcToRelative(44.11f, 44.11f, 0f, false, false, 26.7f, -17.48f)
                curveToRelative(13.66f, -18.8f, 16.81f, -51.32f, 9.37f, -96.66f)
                arcTo(453.85f, 453.85f, 0f, false, false, 153.7f, 12.29f)
                close()
                moveTo(133.36f, 28f)
                curveToRelative(2.08f, 7.25f, 5.14f, 18.7f, 7.92f, 32f)
                horizontalLineTo(98.7f)
                curveToRelative(2.78f, -13.3f, 5.84f, -24.75f, 7.92f, -32f)
                close()
                moveToRelative(5.91f, 127.14f)
                curveToRelative(-4.4f, 6f, -10.52f, 8.86f, -19.28f, 8.86f)
                reflectiveCurveToRelative(-14.88f, -2.82f, -19.28f, -8.86f)
                curveTo(91.88f, 143f, 89.71f, 117.88f, 94.46f, 84f)
                horizontalLineToRelative(51.06f)
                curveTo(150.27f, 117.88f, 148.1f, 143f, 139.27f, 155.14f)
                close()
                moveTo(240f, 56f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 240f, 56f)
                close()
                moveTo(180f, 20f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 180f, 20f)
                close()
                moveToRelative(36f, 84f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 216f, 104f)
                close()
            }
        }.build()
        return _Champagne!!
    }

@Suppress("ObjectPropertyName")
private var _Champagne: ImageVector? = null
