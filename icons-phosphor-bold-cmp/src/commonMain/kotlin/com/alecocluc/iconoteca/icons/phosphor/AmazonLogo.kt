package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.AmazonLogo: ImageVector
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
                moveTo(252f, 168f)
                verticalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineToRelative(-3.09f)
                curveTo(215.56f, 208.41f, 180.25f, 236f, 128f, 236f)
                curveToRelative(-64.6f, 0f, -103.3f, -42.18f, -104.92f, -44f)
                arcTo(12f, 12f, 0f, true, true, 40.92f, 176f)
                curveToRelative(0.3f, 0.33f, 33.48f, 36f, 87.08f, 36f)
                curveToRelative(42.65f, 0f, 72.34f, -22.58f, 82.87f, -32f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(32f)
                arcTo(12f, 12f, 0f, false, true, 252f, 168f)
                close()
                moveTo(156f, 86.08f)
                verticalLineTo(84f)
                arcTo(32f, 32f, 0f, false, false, 97.17f, 66.55f)
                arcToRelative(12f, 12f, 0f, false, true, -20.11f, -13.1f)
                arcTo(56f, 56f, 0f, false, true, 180f, 84f)
                verticalLineToRelative(92f)
                arcToRelative(12f, 12f, 0f, false, true, -23.85f, 1.81f)
                arcTo(56f, 56f, 0f, true, true, 156f, 86.08f)
                close()
                moveTo(156f, 132f)
                arcToRelative(32f, 32f, 0f, true, false, -32f, 32f)
                arcTo(32f, 32f, 0f, false, false, 156f, 132f)
                close()
            }
        }.build()
        return _AmazonLogo!!
    }

@Suppress("ObjectPropertyName")
private var _AmazonLogo: ImageVector? = null
