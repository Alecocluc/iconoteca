package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Detective: ImageVector
    get() {
        if (_Detective != null) {
            return _Detective!!
        }
        _Detective = ImageVector.Builder(
            name = "Detective",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(244f, 104f)
                horizontalLineTo(219.21f)
                lineTo(175.82f, 44.24f)
                arcToRelative(20f, 20f, 0f, false, false, -31.61f, -0.94f)
                lineTo(131.39f, 58.16f)
                curveToRelative(-0.1f, 0.11f, -0.2f, 0.23f, -0.29f, 0.35f)
                arcToRelative(4f, 4f, 0f, false, true, -6.2f, 0f)
                curveToRelative(-0.09f, -0.12f, -0.19f, -0.24f, -0.29f, -0.35f)
                lineTo(111.79f, 43.3f)
                arcToRelative(20f, 20f, 0f, false, false, -31.61f, 0.94f)
                lineTo(36.79f, 104f)
                horizontalLineTo(12f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(244f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(96.62f, 62.45f)
                lineToRelative(9.69f, 11.24f)
                arcToRelative(28f, 28f, 0f, false, false, 43.38f, 0f)
                lineToRelative(9.69f, -11.24f)
                lineTo(189.55f, 104f)
                horizontalLineTo(66.45f)
                close()
                moveTo(180f, 140f)
                arcToRelative(40.07f, 40.07f, 0f, false, false, -39.2f, 32f)
                horizontalLineTo(115.2f)
                arcToRelative(40f, 40f, 0f, true, false, -2.55f, 24f)
                horizontalLineToRelative(30.7f)
                arcTo(40f, 40f, 0f, true, false, 180f, 140f)
                close()
                moveTo(76f, 196f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 76f, 196f)
                close()
                moveToRelative(104f, 0f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 180f, 196f)
                close()
            }
        }.build()
        return _Detective!!
    }

@Suppress("ObjectPropertyName")
private var _Detective: ImageVector? = null
