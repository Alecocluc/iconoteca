package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BugBeetle: ImageVector
    get() {
        if (_BugBeetle != null) {
            return _BugBeetle!!
        }
        _BugBeetle = ImageVector.Builder(
            name = "BugBeetle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(206f, 142f)
                horizontalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(206f)
                verticalLineTo(110f)
                horizontalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(205.75f)
                arcToRelative(77.81f, 77.81f, 0f, false, false, -22.38f, -48.88f)
                lineToRelative(20.87f, -20.88f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                lineTo(174.27f, 41.25f)
                arcToRelative(77.8f, 77.8f, 0f, false, false, -92.53f, 0f)
                lineTo(60.24f, 19.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                lineTo(72.64f, 49.12f)
                arcTo(77.76f, 77.76f, 0f, false, false, 50.25f, 98f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(50f)
                verticalLineToRelative(20f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(50f)
                verticalLineToRelative(10f)
                arcToRelative(78.6f, 78.6f, 0f, false, false, 0.66f, 10f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(53.18f)
                arcToRelative(78f, 78f, 0f, false, false, 149.64f, 0f)
                horizontalLineTo(224f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(205.34f)
                arcToRelative(78.6f, 78.6f, 0f, false, false, 0.66f, -10f)
                close()
                moveTo(128f, 38f)
                arcToRelative(66.07f, 66.07f, 0f, false, true, 65.71f, 60f)
                horizontalLineTo(62.29f)
                arcTo(66.07f, 66.07f, 0f, false, true, 128f, 38f)
                close()
                moveToRelative(6f, 179.71f)
                verticalLineTo(136f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(81.71f)
                arcTo(66.07f, 66.07f, 0f, false, true, 62f, 152f)
                verticalLineTo(110f)
                horizontalLineTo(194f)
                verticalLineToRelative(42f)
                arcTo(66.07f, 66.07f, 0f, false, true, 134f, 217.71f)
                close()
            }
        }.build()
        return _BugBeetle!!
    }

@Suppress("ObjectPropertyName")
private var _BugBeetle: ImageVector? = null
