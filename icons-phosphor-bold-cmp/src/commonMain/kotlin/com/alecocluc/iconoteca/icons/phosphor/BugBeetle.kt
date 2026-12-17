package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BugBeetle: ImageVector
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
                moveTo(224f, 152f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(212f)
                verticalLineTo(112f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(210.45f)
                arcToRelative(83.7f, 83.7f, 0f, false, false, -18.78f, -38.7f)
                lineToRelative(16.82f, -16.81f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                lineToRelative(-18f, 18f)
                arcToRelative(83.7f, 83.7f, 0f, false, false, -91.1f, 0f)
                lineToRelative(-18f, -18f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineTo(64.33f, 49.3f)
                arcTo(83.7f, 83.7f, 0f, false, false, 45.55f, 88f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(44f)
                verticalLineToRelative(16f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(44f)
                arcToRelative(83.55f, 83.55f, 0f, false, false, 1.55f, 16f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(54.15f)
                arcToRelative(84f, 84f, 0f, false, false, 147.7f, 0f)
                horizontalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(210.45f)
                arcTo(83.55f, 83.55f, 0f, false, false, 212f, 152f)
                close()
                moveTo(128f, 44f)
                arcToRelative(60.1f, 60.1f, 0f, false, true, 57.82f, 44f)
                horizontalLineTo(70.18f)
                arcTo(60.1f, 60.1f, 0f, false, true, 128f, 44f)
                close()
                moveToRelative(12f, 166.79f)
                verticalLineTo(140f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(70.79f)
                arcTo(60.09f, 60.09f, 0f, false, true, 68f, 152f)
                verticalLineTo(112f)
                horizontalLineTo(188f)
                verticalLineToRelative(40f)
                arcTo(60.09f, 60.09f, 0f, false, true, 140f, 210.79f)
                close()
            }
        }.build()
        return _BugBeetle!!
    }

@Suppress("ObjectPropertyName")
private var _BugBeetle: ImageVector? = null
