package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.GoogleChromeLogo: ImageVector
    get() {
        if (_GoogleChromeLogo != null) {
            return _GoogleChromeLogo!!
        }
        _GoogleChromeLogo = ImageVector.Builder(
            name = "GoogleChromeLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(168f, 128f)
                arcToRelative(40f, 40f, 0f, true, true, -40f, -40f)
                arcTo(40f, 40f, 0f, false, true, 168f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 16f)
                arcToRelative(88f, 88f, 0f, false, true, 73.72f, 40f)
                horizontalLineTo(128f)
                arcToRelative(48.08f, 48.08f, 0f, false, false, -45.6f, 33f)
                lineToRelative(-23.08f, -40f)
                arcTo(87.89f, 87.89f, 0f, false, true, 128f, 40f)
                close()
                moveToRelative(32f, 88f)
                arcToRelative(32f, 32f, 0f, true, true, -32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 160f, 128f)
                close()
                moveToRelative(-45.28f, 87f)
                arcTo(88f, 88f, 0f, false, true, 49.56f, 88.14f)
                lineTo(86.43f, 152f)
                curveToRelative(0.06f, 0.1f, 0.13f, 0.19f, 0.19f, 0.28f)
                arcTo(48f, 48f, 0f, false, false, 137.82f, 175f)
                close()
                moveToRelative(18f, 0.87f)
                lineTo(169.57f, 152f)
                curveToRelative(0.08f, -0.14f, 0.14f, -0.28f, 0.22f, -0.42f)
                arcToRelative(47.88f, 47.88f, 0f, false, false, -6f, -55.58f)
                horizontalLineTo(210f)
                arcToRelative(88f, 88f, 0f, false, true, -77.29f, 119.87f)
                close()
            }
        }.build()
        return _GoogleChromeLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GoogleChromeLogo: ImageVector? = null
