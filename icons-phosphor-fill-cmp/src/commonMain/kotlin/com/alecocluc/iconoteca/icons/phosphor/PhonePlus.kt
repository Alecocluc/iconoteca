package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.PhonePlus: ImageVector
    get() {
        if (_PhonePlus != null) {
            return _PhonePlus!!
        }
        _PhonePlus = ImageVector.Builder(
            name = "PhonePlus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(231.88f, 175.08f)
                arcTo(56.26f, 56.26f, 0f, false, true, 176f, 224f)
                curveTo(96.6f, 224f, 32f, 159.4f, 32f, 80f)
                arcTo(56.26f, 56.26f, 0f, false, true, 80.92f, 24.12f)
                arcToRelative(16f, 16f, 0f, false, true, 16.62f, 9.52f)
                lineToRelative(21.12f, 47.15f)
                arcToRelative(0.61f, 0.61f, 0f, false, false, 0f, 0.12f)
                arcTo(16f, 16f, 0f, false, true, 117.39f, 96f)
                curveToRelative(-0.18f, 0.27f, -0.37f, 0.52f, -0.57f, 0.77f)
                lineTo(96f, 121.45f)
                curveToRelative(7.49f, 15.22f, 23.41f, 31f, 38.83f, 38.51f)
                lineToRelative(24.34f, -20.71f)
                arcToRelative(8.12f, 8.12f, 0f, false, true, 0.75f, -0.56f)
                arcToRelative(16f, 16f, 0f, false, true, 15.18f, -1.4f)
                lineToRelative(0.12f, 0.06f)
                lineToRelative(47.1f, 21.11f)
                arcTo(16f, 16f, 0f, false, true, 231.88f, 175.08f)
                close()
                moveTo(152f, 80f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(80f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(192f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(64f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
            }
        }.build()
        return _PhonePlus!!
    }

@Suppress("ObjectPropertyName")
private var _PhonePlus: ImageVector? = null
