package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.HandSwipeLeft: ImageVector
    get() {
        if (_HandSwipeLeft != null) {
            return _HandSwipeLeft!!
        }
        _HandSwipeLeft = ImageVector.Builder(
            name = "HandSwipeLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(252f, 56f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(197f)
                lineToRelative(11.51f, 11.51f)
                arcToRelative(12f, 12f, 0f, true, true, -17f, 17f)
                lineToRelative(-32f, -32f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -17f)
                lineToRelative(32f, -32f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, 17f)
                lineTo(197f, 44f)
                horizontalLineToRelative(43f)
                arcTo(12f, 12f, 0f, false, true, 252f, 56f)
                close()
                moveToRelative(-72f, 60f)
                arcToRelative(31.86f, 31.86f, 0f, false, false, -11.22f, 2f)
                arcTo(32f, 32f, 0f, false, false, 132f, 101f)
                verticalLineTo(76f)
                arcToRelative(32f, 32f, 0f, false, false, -64f, 0f)
                verticalLineToRelative(66.83f)
                arcTo(32f, 32f, 0f, false, false, 16.28f, 180f)
                lineToRelative(0.12f, 0.2f)
                lineToRelative(25.31f, 42f)
                arcTo(12f, 12f, 0f, false, false, 62.27f, 209.8f)
                lineTo(37f, 167.92f)
                arcTo(8f, 8f, 0f, false, true, 50.92f, 160f)
                lineToRelative(0.21f, 0.34f)
                lineToRelative(18.68f, 30f)
                arcTo(12f, 12f, 0f, false, false, 92f, 184f)
                verticalLineTo(76f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(68f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(132f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(36f)
                curveToRelative(0f, 11.08f, -1.28f, 21.67f, -3.42f, 28.32f)
                arcToRelative(12f, 12f, 0f, true, false, 22.84f, 7.36f)
                curveToRelative(3f, -9.16f, 4.58f, -21.83f, 4.58f, -35.68f)
                verticalLineTo(148f)
                arcTo(32f, 32f, 0f, false, false, 180f, 116f)
                close()
            }
        }.build()
        return _HandSwipeLeft!!
    }

@Suppress("ObjectPropertyName")
private var _HandSwipeLeft: ImageVector? = null
