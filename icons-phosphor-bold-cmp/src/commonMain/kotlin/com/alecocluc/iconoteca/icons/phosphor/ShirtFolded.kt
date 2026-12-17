package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ShirtFolded: ImageVector
    get() {
        if (_ShirtFolded != null) {
            return _ShirtFolded!!
        }
        _ShirtFolded = ImageVector.Builder(
            name = "ShirtFolded",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 44f)
                horizontalLineTo(177f)
                lineTo(164.49f, 31.51f)
                arcTo(12f, 12f, 0f, false, false, 156.27f, 28f)
                lineTo(156f, 28f)
                horizontalLineTo(100f)
                curveToRelative(-0.29f, 0f, -0.56f, 0f, -0.83f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, -7.66f, 3.47f)
                lineTo(79f, 44f)
                horizontalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 36f, 64f)
                verticalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, false, 200f, 44f)
                close()
                moveTo(96f, 61f)
                lineToRelative(1.48f, -1.48f)
                lineTo(112.92f, 86f)
                lineTo(96f, 102.48f)
                close()
                moveToRelative(32f, 3.21f)
                lineTo(120.89f, 52f)
                horizontalLineToRelative(14.22f)
                close()
                moveTo(160f, 61f)
                verticalLineToRelative(41.51f)
                lineTo(143.08f, 86f)
                lineToRelative(15.44f, -26.47f)
                close()
                moveTo(60f, 68f)
                horizontalLineTo(72f)
                verticalLineToRelative(44f)
                arcToRelative(20f, 20f, 0f, false, false, 34.08f, 14.21f)
                lineTo(116f, 116.5f)
                verticalLineTo(212f)
                horizontalLineTo(60f)
                close()
                moveTo(196f, 212f)
                horizontalLineTo(140f)
                verticalLineTo(116.5f)
                lineToRelative(9.92f, 9.69f)
                arcTo(20f, 20f, 0f, false, false, 184f, 112f)
                verticalLineTo(68f)
                horizontalLineToRelative(12f)
                close()
            }
        }.build()
        return _ShirtFolded!!
    }

@Suppress("ObjectPropertyName")
private var _ShirtFolded: ImageVector? = null
