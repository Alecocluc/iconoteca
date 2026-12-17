package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ShieldWarning: ImageVector
    get() {
        if (_ShieldWarning != null) {
            return _ShieldWarning!!
        }
        _ShieldWarning = ImageVector.Builder(
            name = "ShieldWarning",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 36f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 56f)
                verticalLineTo(114.8f)
                curveToRelative(0f, 92.36f, 78.1f, 123f, 93.75f, 128.18f)
                arcToRelative(19.63f, 19.63f, 0f, false, false, 12.49f, 0f)
                curveTo(149.9f, 237.78f, 228f, 207.16f, 228f, 114.8f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 208f, 36f)
                close()
                moveToRelative(-4f, 78.8f)
                curveToRelative(0f, 73.55f, -60.52f, 99.52f, -76f, 105f)
                curveToRelative(-15.47f, -5.42f, -76f, -31.39f, -76f, -104.95f)
                verticalLineTo(60f)
                horizontalLineTo(204f)
                close()
                moveTo(116f, 132f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(36f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveToRelative(-4f, 40f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 112f, 172f)
                close()
            }
        }.build()
        return _ShieldWarning!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldWarning: ImageVector? = null
