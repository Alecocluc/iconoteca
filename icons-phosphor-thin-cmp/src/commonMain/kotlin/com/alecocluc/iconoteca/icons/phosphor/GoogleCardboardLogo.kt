package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GoogleCardboardLogo: ImageVector
    get() {
        if (_GoogleCardboardLogo != null) {
            return _GoogleCardboardLogo!!
        }
        _GoogleCardboardLogo = ImageVector.Builder(
            name = "GoogleCardboardLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 52f)
                horizontalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 20f, 64f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(92.69f)
                arcToRelative(12f, 12f, 0f, false, false, 8.48f, -3.51f)
                lineToRelative(24f, -24f)
                arcToRelative(4.08f, 4.08f, 0f, false, true, 5.66f, 0f)
                lineToRelative(24f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 8.48f, 3.51f)
                horizontalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 224f, 52f)
                close()
                moveToRelative(4f, 140f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(163.31f)
                arcToRelative(4f, 4f, 0f, false, true, -2.82f, -1.17f)
                lineToRelative(-24f, -24f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineToRelative(-24f, 24f)
                arcTo(4f, 4f, 0f, false, true, 92.69f, 196f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(80f, 100f)
                arcToRelative(28f, 28f, 0f, true, false, 28f, 28f)
                arcTo(28f, 28f, 0f, false, false, 80f, 100f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 80f, 148f)
                close()
                moveToRelative(96f, -48f)
                arcToRelative(28f, 28f, 0f, true, false, 28f, 28f)
                arcTo(28f, 28f, 0f, false, false, 176f, 100f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 176f, 148f)
                close()
            }
        }.build()
        return _GoogleCardboardLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GoogleCardboardLogo: ImageVector? = null
