package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BugBeetle: ImageVector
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
                moveTo(204f, 140f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(204f)
                verticalLineTo(108f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(203.89f)
                arcToRelative(75.8f, 75.8f, 0f, false, false, -23.37f, -50.86f)
                lineToRelative(22.31f, -22.31f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, -5.66f)
                lineTo(174.44f, 43.9f)
                arcToRelative(75.77f, 75.77f, 0f, false, false, -92.88f, 0f)
                lineTo(58.83f, 21.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineTo(75.48f, 49.14f)
                arcTo(75.8f, 75.8f, 0f, false, false, 52.11f, 100f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(52f)
                verticalLineToRelative(24f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(52f)
                verticalLineToRelative(12f)
                arcToRelative(75.41f, 75.41f, 0f, false, false, 1f, 12f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(54.69f)
                arcToRelative(76f, 76f, 0f, false, false, 146.62f, 0f)
                horizontalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(203f)
                arcToRelative(75.41f, 75.41f, 0f, false, false, 1f, -12f)
                close()
                moveTo(128f, 36f)
                arcToRelative(68.08f, 68.08f, 0f, false, true, 67.87f, 64f)
                horizontalLineTo(60.13f)
                arcTo(68.08f, 68.08f, 0f, false, true, 128f, 36f)
                close()
                moveToRelative(4f, 183.87f)
                verticalLineTo(136f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(83.87f)
                arcTo(68.08f, 68.08f, 0f, false, true, 60f, 152f)
                verticalLineTo(108f)
                horizontalLineTo(196f)
                verticalLineToRelative(44f)
                arcTo(68.08f, 68.08f, 0f, false, true, 132f, 219.87f)
                close()
            }
        }.build()
        return _BugBeetle!!
    }

@Suppress("ObjectPropertyName")
private var _BugBeetle: ImageVector? = null
