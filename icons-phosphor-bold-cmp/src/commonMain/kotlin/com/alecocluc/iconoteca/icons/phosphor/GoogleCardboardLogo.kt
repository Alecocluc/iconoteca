package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.GoogleCardboardLogo: ImageVector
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
                moveTo(224f, 44f)
                horizontalLineTo(32f)
                arcTo(20f, 20f, 0f, false, false, 12f, 64f)
                verticalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(92.69f)
                arcToRelative(19.86f, 19.86f, 0f, false, false, 14.14f, -5.86f)
                lineTo(128f, 185f)
                lineToRelative(21.17f, 21.17f)
                arcTo(19.86f, 19.86f, 0f, false, false, 163.31f, 212f)
                horizontalLineTo(224f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, false, 224f, 44f)
                close()
                moveToRelative(-4f, 144f)
                horizontalLineTo(165f)
                lineToRelative(-22.83f, -22.83f)
                arcToRelative(20f, 20f, 0f, false, false, -28.28f, 0f)
                lineTo(91f, 188f)
                horizontalLineTo(36f)
                verticalLineTo(68f)
                horizontalLineTo(220f)
                close()
                moveTo(82f, 160f)
                arcToRelative(34f, 34f, 0f, true, false, -34f, -34f)
                arcTo(34f, 34f, 0f, false, false, 82f, 160f)
                close()
                moveToRelative(0f, -44f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, 10f)
                arcTo(10f, 10f, 0f, false, true, 82f, 116f)
                close()
                moveToRelative(92f, 44f)
                arcToRelative(34f, 34f, 0f, true, false, -34f, -34f)
                arcTo(34f, 34f, 0f, false, false, 174f, 160f)
                close()
                moveToRelative(0f, -44f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, 10f)
                arcTo(10f, 10f, 0f, false, true, 174f, 116f)
                close()
            }
        }.build()
        return _GoogleCardboardLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GoogleCardboardLogo: ImageVector? = null
