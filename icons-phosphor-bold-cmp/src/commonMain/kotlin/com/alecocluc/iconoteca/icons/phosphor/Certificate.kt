package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Certificate: ImageVector
    get() {
        if (_Certificate != null) {
            return _Certificate!!
        }
        _Certificate = ImageVector.Builder(
            name = "Certificate",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 128f)
                arcToRelative(52f, 52f, 0f, true, false, -92f, 33.19f)
                verticalLineTo(220f)
                arcTo(12f, 12f, 0f, false, false, 174f, 230.42f)
                lineTo(196f, 217.82f)
                lineToRelative(22.05f, 12.6f)
                arcTo(12f, 12f, 0f, false, false, 236f, 220f)
                verticalLineTo(161.19f)
                arcTo(51.77f, 51.77f, 0f, false, false, 248f, 128f)
                close()
                moveToRelative(-52f, -28f)
                arcToRelative(28f, 28f, 0f, true, true, -28f, 28f)
                arcTo(28f, 28f, 0f, false, true, 196f, 100f)
                close()
                moveTo(202f, 193.58f)
                arcToRelative(12f, 12f, 0f, false, false, -11.9f, 0f)
                lineTo(180f, 199.32f)
                verticalLineTo(177.47f)
                arcToRelative(51.86f, 51.86f, 0f, false, false, 32f, 0f)
                verticalLineToRelative(21.85f)
                close()
                moveTo(140f, 192f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(40f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, true, 40f, 36f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                arcToRelative(12f, 12f, 0f, false, true, -23.32f, 4f)
                horizontalLineTo(44f)
                verticalLineTo(180f)
                horizontalLineToRelative(84f)
                arcTo(12f, 12f, 0f, false, true, 140f, 192f)
                close()
                moveToRelative(-12f, -52f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(76f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(40f)
                arcTo(12f, 12f, 0f, false, true, 128f, 140f)
                close()
                moveToRelative(0f, -40f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(76f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(40f)
                arcTo(12f, 12f, 0f, false, true, 128f, 100f)
                close()
            }
        }.build()
        return _Certificate!!
    }

@Suppress("ObjectPropertyName")
private var _Certificate: ImageVector? = null
