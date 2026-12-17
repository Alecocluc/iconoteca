package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Park: ImageVector
    get() {
        if (_Park != null) {
            return _Park!!
        }
        _Park = ImageVector.Builder(
            name = "Park",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 194f)
                horizontalLineTo(198f)
                verticalLineTo(166f)
                horizontalLineToRelative(26f)
                arcToRelative(6f, 6f, 0f, false, false, 5.82f, -7.46f)
                lineToRelative(-32f, -128f)
                arcToRelative(6f, 6f, 0f, false, false, -11.64f, 0f)
                lineToRelative(-32f, 128f)
                arcTo(6f, 6f, 0f, false, false, 160f, 166f)
                horizontalLineToRelative(26f)
                verticalLineToRelative(28f)
                horizontalLineTo(118f)
                verticalLineTo(174f)
                horizontalLineToRelative(10f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(118f)
                verticalLineTo(142f)
                horizontalLineToRelative(10f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(50f)
                verticalLineToRelative(20f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(50f)
                verticalLineToRelative(20f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(232f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(192f, 56.74f)
                lineTo(216.32f, 154f)
                horizontalLineTo(167.68f)
                close()
                moveTo(62f, 142f)
                horizontalLineToRelative(44f)
                verticalLineToRelative(20f)
                horizontalLineTo(62f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineToRelative(44f)
                verticalLineToRelative(20f)
                horizontalLineTo(62f)
                close()
                moveToRelative(54f, -80f)
                arcTo(26f, 26f, 0f, true, false, 90f, 68f)
                arcTo(26f, 26f, 0f, false, false, 116f, 94f)
                close()
                moveToRelative(0f, -40f)
                arcToRelative(14f, 14f, 0f, true, true, -14f, 14f)
                arcTo(14f, 14f, 0f, false, true, 116f, 54f)
                close()
            }
        }.build()
        return _Park!!
    }

@Suppress("ObjectPropertyName")
private var _Park: ImageVector? = null
