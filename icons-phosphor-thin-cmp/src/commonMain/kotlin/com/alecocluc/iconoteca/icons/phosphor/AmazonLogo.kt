package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.AmazonLogo: ImageVector
    get() {
        if (_AmazonLogo != null) {
            return _AmazonLogo!!
        }
        _AmazonLogo = ImageVector.Builder(
            name = "AmazonLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(244f, 168f)
                verticalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(177.66f)
                lineToRelative(-9.1f, 9.1f)
                curveTo(224.52f, 189.37f, 188.3f, 228f, 128f, 228f)
                curveToRelative(-61.08f, 0f, -97.45f, -39.64f, -99f, -41.32f)
                arcTo(4f, 4f, 0f, false, true, 35f, 181.32f)
                curveToRelative(0.35f, 0.39f, 35.63f, 38.68f, 93f, 38.68f)
                reflectiveCurveToRelative(92.68f, -38.29f, 93f, -38.68f)
                lineToRelative(0.14f, -0.15f)
                lineToRelative(9.17f, -9.17f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(32f)
                arcTo(4f, 4f, 0f, false, true, 244f, 168f)
                close()
                moveToRelative(-80f, -62.49f)
                verticalLineTo(84f)
                arcTo(40f, 40f, 0f, false, false, 88.36f, 65.82f)
                arcToRelative(4f, 4f, 0f, true, true, -7.12f, -3.64f)
                arcTo(48f, 48f, 0f, false, true, 172f, 84f)
                verticalLineToRelative(92f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(158.49f)
                arcToRelative(48f, 48f, 0f, true, true, 0f, -53f)
                close()
                moveTo(164f, 132f)
                arcToRelative(40f, 40f, 0f, true, false, -40f, 40f)
                arcTo(40f, 40f, 0f, false, false, 164f, 132f)
                close()
            }
        }.build()
        return _AmazonLogo!!
    }

@Suppress("ObjectPropertyName")
private var _AmazonLogo: ImageVector? = null
