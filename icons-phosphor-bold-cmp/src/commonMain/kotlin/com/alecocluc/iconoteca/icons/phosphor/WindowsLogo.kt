package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.WindowsLogo: ImageVector
    get() {
        if (_WindowsLogo != null) {
            return _WindowsLogo!!
        }
        _WindowsLogo = ImageVector.Builder(
            name = "WindowsLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(107.69f, 51.88f)
                arcToRelative(12f, 12f, 0f, false, false, -9.84f, -2.6f)
                lineToRelative(-60f, 10.91f)
                arcTo(12f, 12f, 0f, false, false, 28f, 72f)
                verticalLineToRelative(36f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(60f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(61.09f)
                arcTo(12f, 12f, 0f, false, false, 107.69f, 51.88f)
                close()
                moveTo(88f, 96f)
                horizontalLineTo(52f)
                verticalLineTo(82f)
                lineToRelative(36f, -6.54f)
                close()
                moveTo(223.69f, 30.79f)
                arcToRelative(12f, 12f, 0f, false, false, -9.84f, -2.6f)
                lineTo(137.85f, 42f)
                arcTo(12f, 12f, 0f, false, false, 128f, 53.82f)
                verticalLineTo(108f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(76f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 223.69f, 30.79f)
                close()
                moveTo(204f, 96f)
                horizontalLineTo(152f)
                verticalLineTo(63.83f)
                lineToRelative(52f, -9.45f)
                close()
                moveTo(100f, 136f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(36f)
                arcToRelative(12f, 12f, 0f, false, false, 9.85f, 11.81f)
                lineToRelative(60f, 10.91f)
                arcTo(12f, 12f, 0f, false, false, 112f, 194.91f)
                verticalLineTo(148f)
                arcTo(12f, 12f, 0f, false, false, 100f, 136f)
                close()
                moveTo(88f, 180.53f)
                lineTo(52f, 174f)
                verticalLineTo(160f)
                horizontalLineTo(88f)
                close()
                moveTo(216f, 136f)
                horizontalLineTo(140f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(54.18f)
                arcTo(12f, 12f, 0f, false, false, 137.85f, 214f)
                lineToRelative(76f, 13.82f)
                arcTo(12f, 12f, 0f, false, false, 228f, 216f)
                verticalLineTo(148f)
                arcTo(12f, 12f, 0f, false, false, 216f, 136f)
                close()
                moveToRelative(-12f, 65.62f)
                lineToRelative(-52f, -9.45f)
                verticalLineTo(160f)
                horizontalLineToRelative(52f)
                close()
            }
        }.build()
        return _WindowsLogo!!
    }

@Suppress("ObjectPropertyName")
private var _WindowsLogo: ImageVector? = null
