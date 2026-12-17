package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Brain: ImageVector
    get() {
        if (_Brain != null) {
            return _Brain!!
        }
        _Brain = ImageVector.Builder(
            name = "Brain",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(252f, 124f)
                arcToRelative(60.14f, 60.14f, 0f, false, false, -32f, -53.08f)
                arcToRelative(52f, 52f, 0f, false, false, -92f, -32.11f)
                arcTo(52f, 52f, 0f, false, false, 36f, 70.92f)
                arcToRelative(60f, 60f, 0f, false, false, 0f, 106.14f)
                arcToRelative(52f, 52f, 0f, false, false, 92f, 32.13f)
                arcToRelative(52f, 52f, 0f, false, false, 92f, -32.13f)
                arcTo(60.05f, 60.05f, 0f, false, false, 252f, 124f)
                close()
                moveTo(88f, 204f)
                arcToRelative(28f, 28f, 0f, false, true, -26.85f, -20.07f)
                curveToRelative(1f, 0f, 1.89f, 0.07f, 2.85f, 0.07f)
                horizontalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(64f)
                arcTo(36f, 36f, 0f, false, true, 52f, 90.05f)
                arcToRelative(12f, 12f, 0f, false, false, 8f, -11.32f)
                verticalLineTo(72f)
                arcToRelative(28f, 28f, 0f, false, true, 56f, 0f)
                verticalLineToRelative(60.15f)
                arcToRelative(52.43f, 52.43f, 0f, false, false, -12.4f, -5.77f)
                arcToRelative(12f, 12f, 0f, false, false, -7.2f, 22.9f)
                arcTo(28f, 28f, 0f, false, true, 88f, 204f)
                close()
                moveToRelative(104f, -44f)
                horizontalLineToRelative(-8f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(8f)
                curveToRelative(1f, 0f, 1.9f, 0f, 2.85f, -0.07f)
                arcToRelative(28f, 28f, 0f, true, true, -35.18f, -34.67f)
                arcToRelative(12f, 12f, 0f, false, false, -7.13f, -22.92f)
                arcTo(52f, 52f, 0f, false, false, 140f, 132.15f)
                verticalLineTo(72f)
                arcToRelative(28f, 28f, 0f, false, true, 56f, 0f)
                verticalLineToRelative(6.73f)
                arcToRelative(12f, 12f, 0f, false, false, 8f, 11.32f)
                arcToRelative(36f, 36f, 0f, false, true, -12f, 70f)
                close()
                moveToRelative(16f, -44f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, -40f)
                verticalLineTo(84f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                arcTo(12f, 12f, 0f, false, true, 208f, 116f)
                close()
                moveTo(60f, 128f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                arcTo(16f, 16f, 0f, false, false, 76f, 88f)
                verticalLineTo(84f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(4f)
                arcTo(40f, 40f, 0f, false, true, 60f, 128f)
                close()
            }
        }.build()
        return _Brain!!
    }

@Suppress("ObjectPropertyName")
private var _Brain: ImageVector? = null
