package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PhonePlus: ImageVector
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
                moveTo(224f, 154.8f)
                lineToRelative(-47.09f, -21.1f)
                lineToRelative(-0.18f, -0.08f)
                arcToRelative(19.89f, 19.89f, 0f, false, false, -19f, 1.74f)
                arcToRelative(13.08f, 13.08f, 0f, false, false, -1.12f, 0.84f)
                lineToRelative(-22.31f, 19f)
                curveToRelative(-13f, -7.05f, -26.43f, -20.37f, -33.49f, -33.21f)
                lineToRelative(19.06f, -22.66f)
                arcToRelative(10.67f, 10.67f, 0f, false, false, 0.85f, -1.15f)
                arcToRelative(20f, 20f, 0f, false, false, 1.66f, -18.83f)
                arcToRelative(1.42f, 1.42f, 0f, false, true, -0.08f, -0.18f)
                lineTo(101.2f, 32f)
                arcTo(20.05f, 20.05f, 0f, false, false, 80.42f, 20.15f)
                arcTo(60.27f, 60.27f, 0f, false, false, 28f, 80f)
                curveToRelative(0f, 81.61f, 66.39f, 148f, 148f, 148f)
                arcToRelative(60.27f, 60.27f, 0f, false, false, 59.85f, -52.42f)
                arcTo(20.06f, 20.06f, 0f, false, false, 224f, 154.8f)
                close()
                moveTo(176f, 204f)
                arcTo(124.15f, 124.15f, 0f, false, true, 52f, 80f)
                arcTo(36.27f, 36.27f, 0f, false, true, 80.48f, 44.47f)
                lineToRelative(18.82f, 42f)
                lineToRelative(-19.16f, 22.8f)
                arcToRelative(10.75f, 10.75f, 0f, false, false, -0.86f, 1.15f)
                arcTo(20f, 20f, 0f, false, false, 78f, 130.08f)
                curveToRelative(9.42f, 19.28f, 28.83f, 38.56f, 48.31f, 48f)
                arcTo(20f, 20f, 0f, false, false, 146f, 176.63f)
                arcToRelative(11.63f, 11.63f, 0f, false, false, 1.11f, -0.85f)
                lineToRelative(22.43f, -19.07f)
                lineToRelative(42f, 18.81f)
                arcTo(36.29f, 36.29f, 0f, false, true, 176f, 204f)
                close()
                moveTo(140f, 72f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(20f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(60f)
                horizontalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(196f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(84f)
                horizontalLineTo(152f)
                arcTo(12f, 12f, 0f, false, true, 140f, 72f)
                close()
            }
        }.build()
        return _PhonePlus!!
    }

@Suppress("ObjectPropertyName")
private var _PhonePlus: ImageVector? = null
