package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Swatches: ImageVector
    get() {
        if (_Swatches != null) {
            return _Swatches!!
        }
        _Swatches = ImageVector.Builder(
            name = "Swatches",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(127.88f, 43.11f)
                lineToRelative(-25f, 143.14f)
                arcToRelative(35.71f, 35.71f, 0f, false, true, -41.34f, 29.2f)
                horizontalLineToRelative(0f)
                arcToRelative(36f, 36f, 0f, false, true, -28.95f, -41.71f)
                lineToRelative(25f, -143.13f)
                arcToRelative(8f, 8f, 0f, false, true, 9.19f, -6.49f)
                lineToRelative(54.67f, 9.73f)
                arcTo(8f, 8f, 0f, false, true, 127.88f, 43.11f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 180f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 80f, 180f)
                close()
                moveToRelative(152f, -23.81f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(68f)
                arcToRelative(46.36f, 46.36f, 0f, false, true, -7.94f, -0.68f)
                arcToRelative(44f, 44f, 0f, false, true, -35.43f, -50.95f)
                lineToRelative(25f, -143.13f)
                arcToRelative(15.94f, 15.94f, 0f, false, true, 18.47f, -13f)
                lineTo(122.84f, 26f)
                arcToRelative(16f, 16f, 0f, false, true, 12.92f, 18.52f)
                lineToRelative(-12.08f, 69f)
                lineTo(191.49f, 89f)
                arcToRelative(16f, 16f, 0f, false, true, 20.45f, 9.52f)
                lineTo(231f, 150.69f)
                arcTo(18.35f, 18.35f, 0f, false, true, 232f, 156.19f)
                close()
                moveTo(95f, 184.87f)
                lineTo(120f, 41.74f)
                lineTo(65.46f, 32f)
                lineToRelative(-25f, 143.1f)
                arcTo(28f, 28f, 0f, false, false, 62.9f, 207.57f)
                arcTo(27.29f, 27.29f, 0f, false, false, 83.46f, 203f)
                arcTo(27.84f, 27.84f, 0f, false, false, 95f, 184.87f)
                close()
                moveTo(108.78f, 195f)
                lineTo(216f, 156.11f)
                lineTo(196.92f, 104f)
                lineTo(120.5f, 131.7f)
                lineToRelative(-9.78f, 55.92f)
                arcTo(44.63f, 44.63f, 0f, false, true, 108.78f, 195f)
                close()
                moveTo(216f, 173.12f)
                lineTo(119.74f, 208f)
                horizontalLineTo(216f)
                close()
            }
        }.build()
        return _Swatches!!
    }

@Suppress("ObjectPropertyName")
private var _Swatches: ImageVector? = null
