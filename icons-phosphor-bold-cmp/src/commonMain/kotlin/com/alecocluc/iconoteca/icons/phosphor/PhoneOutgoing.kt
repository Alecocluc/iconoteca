package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PhoneOutgoing: ImageVector
    get() {
        if (_PhoneOutgoing != null) {
            return _PhoneOutgoing!!
        }
        _PhoneOutgoing = ImageVector.Builder(
            name = "PhoneOutgoing",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(151.52f, 104.48f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -17f)
                lineTo(179f, 60f)
                horizontalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(77f)
                lineToRelative(-27.51f, 27.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                close()
                moveToRelative(84.33f, 71.1f)
                arcTo(60.27f, 60.27f, 0f, false, true, 176f, 228f)
                curveTo(94.39f, 228f, 28f, 161.61f, 28f, 80f)
                arcTo(60.27f, 60.27f, 0f, false, true, 80.42f, 20.15f)
                arcTo(20.05f, 20.05f, 0f, false, true, 101.2f, 32f)
                lineToRelative(21.11f, 47.13f)
                arcToRelative(1.42f, 1.42f, 0f, false, false, 0.08f, 0.18f)
                arcToRelative(20f, 20f, 0f, false, true, -1.66f, 18.83f)
                arcToRelative(10.67f, 10.67f, 0f, false, true, -0.85f, 1.15f)
                lineTo(100.82f, 122f)
                curveToRelative(7.06f, 12.84f, 20.5f, 26.16f, 33.49f, 33.21f)
                lineToRelative(22.31f, -19f)
                arcToRelative(13.08f, 13.08f, 0f, false, true, 1.12f, -0.84f)
                arcToRelative(19.91f, 19.91f, 0f, false, true, 19f, -1.74f)
                lineToRelative(0.18f, 0.08f)
                lineTo(224f, 154.8f)
                arcTo(20.06f, 20.06f, 0f, false, true, 235.85f, 175.58f)
                close()
                moveToRelative(-24.31f, -0.06f)
                lineToRelative(-42f, -18.81f)
                lineToRelative(-22.43f, 19.07f)
                arcToRelative(11.63f, 11.63f, 0f, false, true, -1.11f, 0.85f)
                arcTo(20f, 20f, 0f, false, true, 126.31f, 178f)
                curveToRelative(-19.48f, -9.4f, -38.89f, -28.68f, -48.31f, -48f)
                arcToRelative(20f, 20f, 0f, false, true, 1.28f, -19.64f)
                arcToRelative(10.75f, 10.75f, 0f, false, true, 0.86f, -1.15f)
                lineTo(99.3f, 86.5f)
                lineToRelative(-18.82f, -42f)
                arcTo(36.29f, 36.29f, 0f, false, false, 52f, 80f)
                arcTo(124.15f, 124.15f, 0f, false, false, 176f, 204f)
                arcTo(36.29f, 36.29f, 0f, false, false, 211.54f, 175.52f)
                close()
            }
        }.build()
        return _PhoneOutgoing!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneOutgoing: ImageVector? = null
