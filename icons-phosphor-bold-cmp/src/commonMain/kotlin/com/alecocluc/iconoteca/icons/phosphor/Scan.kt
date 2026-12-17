package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Scan: ImageVector
    get() {
        if (_Scan != null) {
            return _Scan!!
        }
        _Scan = ImageVector.Builder(
            name = "Scan",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 40f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(52f)
                horizontalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(40f)
                arcTo(12f, 12f, 0f, false, true, 228f, 40f)
                close()
                moveTo(80f, 204f)
                horizontalLineTo(52f)
                verticalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(136f, -40f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(28f)
                horizontalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(176f)
                arcTo(12f, 12f, 0f, false, false, 216f, 164f)
                close()
                moveTo(40f, 92f)
                arcTo(12f, 12f, 0f, false, false, 52f, 80f)
                verticalLineTo(52f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 40f)
                verticalLineTo(80f)
                arcTo(12f, 12f, 0f, false, false, 40f, 92f)
                close()
                moveToRelative(124f, 92f)
                horizontalLineTo(92f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(92f)
                arcTo(20f, 20f, 0f, false, true, 92f, 72f)
                horizontalLineToRelative(72f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                verticalLineToRelative(72f)
                arcTo(20f, 20f, 0f, false, true, 164f, 184f)
                close()
                moveToRelative(-4f, -88f)
                horizontalLineTo(96f)
                verticalLineToRelative(64f)
                horizontalLineToRelative(64f)
                close()
            }
        }.build()
        return _Scan!!
    }

@Suppress("ObjectPropertyName")
private var _Scan: ImageVector? = null
