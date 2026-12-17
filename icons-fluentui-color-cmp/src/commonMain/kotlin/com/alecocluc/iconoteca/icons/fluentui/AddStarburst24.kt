package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.AddStarburst24: ImageVector
    get() {
        if (_AddStarburst24 != null) {
            return _AddStarburst24!!
        }
        _AddStarburst24 = ImageVector.Builder(
            name = "AddStarburst24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFFC470), 0.25f to Color(0xFFFF835C), 0.55f to Color(0xFFF24A9D), 0.81f to Color(0xFFB339F0), center = Offset(26.24f, 26.21f), radius = 48.6467f, tileMode = TileMode.Clamp),
            ) {
                moveTo(12.8f, 1.38f)
                arcToRelative(1f, 1f, 0f, false, false, -1.59f, 0f)
                lineTo(9.81f, 3.2f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.3f, 0.08f)
                lineTo(7.38f, 2.4f)
                arcTo(1f, 1f, 0f, false, false, 6f, 3.2f)
                lineTo(5.7f, 5.48f)
                curveToRelative(-0.02f, 0.11f, -0.1f, 0.2f, -0.22f, 0.21f)
                lineToRelative(-2.28f, 0.32f)
                arcToRelative(1f, 1f, 0f, false, false, -0.79f, 1.37f)
                lineToRelative(0.87f, 2.13f)
                curveToRelative(0.04f, 0.1f, 0.01f, 0.22f, -0.08f, 0.29f)
                lineTo(1.4f, 11.2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.58f)
                lineTo(3.2f, 14.2f)
                curveToRelative(0.1f, 0.07f, 0.12f, 0.19f, 0.08f, 0.3f)
                lineToRelative(-0.87f, 2.13f)
                arcToRelative(1f, 1f, 0f, false, false, 0.8f, 1.36f)
                lineToRelative(2.27f, 0.32f)
                curveToRelative(0.11f, 0.01f, 0.2f, 0.1f, 0.22f, 0.21f)
                lineTo(6f, 20.8f)
                arcToRelative(1f, 1f, 0f, false, false, 1.37f, 0.79f)
                lineToRelative(2.13f, -0.87f)
                curveToRelative(0.1f, -0.04f, 0.22f, 0f, 0.3f, 0.08f)
                lineToRelative(1.4f, 1.82f)
                arcToRelative(1f, 1f, 0f, false, false, 1.58f, 0f)
                lineToRelative(1.42f, -1.82f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, 0.29f, -0.08f)
                lineToRelative(2.13f, 0.87f)
                arcTo(1f, 1f, 0f, false, false, 18f, 20.8f)
                lineToRelative(0.31f, -2.28f)
                curveToRelative(0.02f, -0.11f, 0.1f, -0.2f, 0.21f, -0.21f)
                lineToRelative(2.28f, -0.32f)
                arcToRelative(1f, 1f, 0f, false, false, 0.8f, -1.36f)
                lineToRelative(-0.87f, -2.14f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, 0.07f, -0.29f)
                lineToRelative(1.82f, -1.41f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.58f)
                lineTo(20.8f, 9.8f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.07f, -0.3f)
                lineToRelative(0.86f, -2.12f)
                arcTo(1f, 1f, 0f, false, false, 20.8f, 6f)
                lineToRelative(-2.28f, -0.32f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.2f, -0.21f)
                lineTo(18f, 3.2f)
                arcToRelative(1f, 1f, 0f, false, false, -1.37f, -0.79f)
                lineToRelative(-2.13f, 0.87f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.3f, -0.08f)
                lineToRelative(-1.4f, -1.82f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.02f to Color(0xFFFFC8D7), 0.81f to Color(0xFFFFFFFF), start = Offset(16.31f, 19.82f), end = Offset(5.81f, 13.03f), tileMode = TileMode.Clamp),
                fillAlpha = 0.95f,
            ) {
                moveTo(12f, 7f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.5f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-3.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.5f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _AddStarburst24!!
    }

@Suppress("ObjectPropertyName")
private var _AddStarburst24: ImageVector? = null
