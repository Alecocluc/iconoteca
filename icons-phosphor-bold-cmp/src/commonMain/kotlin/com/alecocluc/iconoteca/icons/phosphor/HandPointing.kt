package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.HandPointing: ImageVector
    get() {
        if (_HandPointing != null) {
            return _HandPointing!!
        }
        _HandPointing = ImageVector.Builder(
            name = "HandPointing",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188f, 84f)
                arcToRelative(31.94f, 31.94f, 0f, false, false, -11.22f, 2f)
                arcTo(32f, 32f, 0f, false, false, 140f, 69f)
                verticalLineTo(44f)
                arcToRelative(32f, 32f, 0f, false, false, -64f, 0f)
                verticalLineToRelative(66.83f)
                arcTo(32f, 32f, 0f, false, false, 24.25f, 148f)
                lineToRelative(4.68f, 8.24f)
                curveTo(63.11f, 216.48f, 78.72f, 244f, 128f, 244f)
                arcToRelative(92.1f, 92.1f, 0f, false, false, 92f, -92f)
                verticalLineTo(116f)
                arcTo(32f, 32f, 0f, false, false, 188f, 84f)
                close()
                moveToRelative(8f, 68f)
                arcToRelative(68.08f, 68.08f, 0f, false, true, -68f, 68f)
                curveToRelative(-34f, 0f, -43.49f, -14.45f, -78.2f, -75.65f)
                lineToRelative(-4.69f, -8.28f)
                arcToRelative(0.16f, 0.16f, 0f, false, true, 0f, -0.07f)
                arcToRelative(8f, 8f, 0f, false, true, 13.86f, -8f)
                curveToRelative(0.06f, 0.12f, 0.13f, 0.23f, 0.2f, 0.35f)
                lineToRelative(18.68f, 30f)
                arcTo(12f, 12f, 0f, false, false, 100f, 152f)
                verticalLineTo(44f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(68f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(100f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _HandPointing!!
    }

@Suppress("ObjectPropertyName")
private var _HandPointing: ImageVector? = null
